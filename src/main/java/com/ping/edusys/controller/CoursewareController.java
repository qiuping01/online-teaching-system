package com.ping.edusys.controller;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ping.edusys.common.BaseResponse;
import com.ping.edusys.common.DeleteRequest;
import com.ping.edusys.common.ResultUtils;
import com.ping.edusys.exception.BusinessException;
import com.ping.edusys.exception.ErrorCode;
import com.ping.edusys.exception.ThrowUtils;
import com.ping.edusys.model.dto.courseware.CoursewareAddRequest;
import com.ping.edusys.model.dto.courseware.CoursewareQueryRequest;
import com.ping.edusys.model.dto.courseware.CoursewareUpdateRequest;
import com.ping.edusys.model.entity.Courseware;
import com.ping.edusys.model.entity.User;
import com.ping.edusys.model.enums.UserRoleEnum;
import com.ping.edusys.model.vo.CoursewareVO;
import com.ping.edusys.service.CoursewareService;
import com.ping.edusys.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * 课件接口
 */
@Slf4j
@RestController
@RequestMapping("/courseware")
public class CoursewareController {

    @Resource
    private UserService userService;

    @Resource
    private CoursewareService courseService;

    @Resource
    private CoursewareService coursewareService;

    @Value("${file.upload.path:uploads}") // 配置文件可覆盖
    private String uploadPath;

    /**
     * 创建/添加 新课件（仅管理员）
     */
    @PostMapping("/add")
    public BaseResponse<Long> coursewareAdd(@RequestBody CoursewareAddRequest coursewareAddRequest, HttpServletRequest request) {
        User loginUser = userService.getLoginUser(request);
        if (loginUser.getUserRole().equals(UserRoleEnum.USER.getValue())) {
            throw new BusinessException(ErrorCode.NO_AUTH_ERROR, "学生无权操作");
        }
        ThrowUtils.throwIf(coursewareAddRequest == null, ErrorCode.PARAMS_ERROR);
        Courseware courseware = new Courseware();
        BeanUtils.copyProperties(coursewareAddRequest, courseware);
        courseware.setCreateTime(new Date());
        courseware.setUploadUserId(loginUser.getId());
        boolean result = coursewareService.save(courseware);
        ThrowUtils.throwIf(!result, ErrorCode.OPERATION_ERROR);
        return ResultUtils.success(courseware.getId());
    }

    /**
     * 根据 id 获取课件
     */
    @GetMapping("/get")
    public BaseResponse<Courseware> getCoursewareById(long id, HttpServletRequest request) {
        ThrowUtils.throwIf(id <= 0, ErrorCode.PARAMS_ERROR);
        Courseware courseware = coursewareService.getById(id);
        ThrowUtils.throwIf(courseware == null, ErrorCode.NOT_FOUND_ERROR);
        return ResultUtils.success(courseware);
    }

    /**
     * 根据 id 获取包装类
     */
    @GetMapping("/get/vo")
    public BaseResponse<CoursewareVO> getCoursewareVOById(long id, HttpServletRequest request) {
        BaseResponse<Courseware> response = getCoursewareById(id, null);
        Courseware courseware = response.getData();
        return ResultUtils.success(coursewareService.getCoursewareVO(courseware));
    }

    /**
     * 删除课件
     */
    @PostMapping("/delete")
    public BaseResponse<Boolean> courseDelete(@RequestBody DeleteRequest deleteRequest) {
        if (deleteRequest.getId() <= 0 || deleteRequest == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        boolean result = coursewareService.removeById(deleteRequest.getId());
        return ResultUtils.success(result);
    }

    /**
     * 更新课件
     */
    @PostMapping("/update")
    public BaseResponse<Boolean> courseUpdate(@RequestBody CoursewareUpdateRequest courseUpdateRequest, HttpServletRequest request) {
        User loginUser = userService.getLoginUser(request);
        if (loginUser.getUserRole().equals(UserRoleEnum.USER.getValue())) {
            throw new BusinessException(ErrorCode.NO_AUTH_ERROR, "学生无权操作");
        }
        ThrowUtils.throwIf(courseUpdateRequest == null || courseUpdateRequest.getId() == null
                , ErrorCode.PARAMS_ERROR);
        Courseware courseware = new Courseware();
        BeanUtils.copyProperties(courseUpdateRequest, courseware);
        boolean result = coursewareService.updateById(courseware);
        ThrowUtils.throwIf(!result, ErrorCode.OPERATION_ERROR);
        return ResultUtils.success(true);
    }

    /**
     * 分页获取课件封装列表
     */
    @PostMapping("/list/page/vo")
    public BaseResponse<Page<CoursewareVO>> listCoursewareVOByPage(@RequestBody CoursewareQueryRequest courseQueryRequest, HttpServletRequest request) {
        ThrowUtils.throwIf(courseQueryRequest == null, ErrorCode.PARAMS_ERROR);
        long current = courseQueryRequest.getCurrent();
        long pageSize = courseQueryRequest.getPageSize();
        Page<Courseware> coursePage = courseService.page(new Page<>(current, pageSize)
                , coursewareService.getQueryWrapper(courseQueryRequest));
        Page<CoursewareVO> courseVOPage = new Page<>(current, pageSize, coursePage.getTotal());
        List<CoursewareVO> courseVOList = coursewareService.getCoursewareVOList(coursePage.getRecords());
        courseVOPage.setRecords(courseVOList);
        return ResultUtils.success(courseVOPage);
    }

    /**
     * 文件上传（仅教师和管理员）
     *
     * @param file     上传的文件
     * @param courseId 所属课程ID
     * @param title    课件标题
     * @param request  HTTP请求
     * @return 新课件ID
     */
    @PostMapping("/upload")
    public BaseResponse<Long> uploadCourseware(
            @RequestParam("file") MultipartFile file,
            @RequestParam("courseId") Long courseId,
            @RequestParam("title") String title,
            HttpServletRequest request) {

        // 1. 权限校验
        User loginUser = userService.getLoginUser(request);
        if (loginUser.getUserRole().equals(UserRoleEnum.USER.getValue())) {
            throw new BusinessException(ErrorCode.NO_AUTH_ERROR, "学生无权操作");
        }

        // 2. 参数校验
        if (file.isEmpty() || courseId == null || StrUtil.isBlank(title)) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }

        // 3. 使用 Hutool 处理文件保存
        String originalFilename = file.getOriginalFilename();
        String fileType = FileUtil.extName(originalFilename);      // 获取文件扩展名
        long fileSize = file.getSize();

        // 按日期分目录存储
        String dateDir = DateUtil.format(new Date(), "yyyyMMdd");
        File dir = FileUtil.mkdir(FileUtil.file(uploadPath, dateDir)); // 自动创建目录（不存在则创建）

        // 生成唯一文件名
        String newFileName = IdUtil.fastSimpleUUID() + "." + fileType;
        File destFile = FileUtil.file(dir, newFileName);

        // 使用 Hutool 将 MultipartFile 写入目标文件
        try (InputStream inputStream = file.getInputStream()) {
            FileUtil.writeFromStream(inputStream, destFile);
        } catch (IOException e) {
            log.error("文件上传失败，目标路径：{}，原文件名：{}", destFile.getAbsolutePath(), originalFilename, e);
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "文件上传失败，请稍后重试");
        }

        // 4. 构建课件实体
        Courseware courseware = new Courseware();
        courseware.setCourseId(courseId);
        courseware.setTitle(title);
        courseware.setFileUrl(dateDir + "/" + newFileName);      // 存储相对路径
        courseware.setFileName(originalFilename);
        courseware.setFileSize(fileSize);
        courseware.setFileType(fileType);
        courseware.setUploadUserId(loginUser.getId());
        courseware.setCreateTime(new Date());

        // 5. 保存到数据库
        boolean saved = coursewareService.save(courseware);
        if (!saved) {
            // 数据库保存失败，删除已上传的文件
            FileUtil.del(destFile);
            throw new BusinessException(ErrorCode.OPERATION_ERROR, "课件保存失败");
        }

        return ResultUtils.success(courseware.getId());
    }

    @GetMapping("/download")
    public ResponseEntity<byte[]> downloadCourseware(@RequestParam("id") Long id,
                                                      HttpServletRequest request) {
        Courseware courseware = coursewareService.getById(id);
        File file = new File(uploadPath + File.separator + courseware.getFileUrl());
        if (!file.exists()) {
            throw new BusinessException(ErrorCode.NOT_FOUND_ERROR, "文件不存在");
        }

        try {
            // 将整个文件读成字节数组
            byte[] data = java.nio.file.Files.readAllBytes(file.toPath());
            // 处理文件名（防止中文乱码）
            String encodedFileName = URLEncoder.encode(courseware.getFileName(), StandardCharsets.UTF_8.name()) // 空格会被编码成 + 号
                    .replaceAll("\\+", "%20"); // 处理空格的编码，HTTP 规范要求空格应该被编码成 %20

            // 设置响应头
            HttpHeaders headers = new HttpHeaders();
            // application/octet-stream 表示"二进制流"，浏览器会触发下载
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
            // attachment; filename=xxx 表示"作为附件下载"，并提供文件名
            headers.setContentDispositionFormData("attachment", encodedFileName);
            // 告诉浏览器文件有多大（字节）
            headers.setContentLength(data.length);

            // 更新下载次数
            courseware.setDownloadCnt(courseware.getDownloadCnt() + 1);
            coursewareService.updateById(courseware);

            return ResponseEntity.ok().headers(headers).body(data);
        } catch (IOException e) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "文件读取失败");
        }
    }

}