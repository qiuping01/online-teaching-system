package com.ping.edusys.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ping.edusys.common.BaseResponse;
import com.ping.edusys.common.DeleteRequest;
import com.ping.edusys.common.ResultUtils;
import com.ping.edusys.exception.BusinessException;
import com.ping.edusys.exception.ErrorCode;
import com.ping.edusys.exception.ThrowUtils;
import com.ping.edusys.model.dto.course.CourseAddRequest;
import com.ping.edusys.model.dto.course.CoursePublishRequest;
import com.ping.edusys.model.dto.course.CourseQueryRequest;
import com.ping.edusys.model.dto.course.CourseUpdateRequest;
import com.ping.edusys.model.entity.Course;
import com.ping.edusys.model.entity.User;
import com.ping.edusys.model.enums.CourseStatusEnum;
import com.ping.edusys.model.enums.UserRoleEnum;
import com.ping.edusys.model.vo.CourseVO;
import com.ping.edusys.service.CourseService;
import com.ping.edusys.service.UserService;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.Date;
import java.util.List;

/**
 * 课程接口
 */
@RestController
@RequestMapping("/course")
public class CourseController {

    @Resource
    private UserService userService;

    @Resource
    private CourseService courseService;

    /**
     * 创建/添加 新课程（仅管理员）
     */
    @PostMapping("/add")
    public BaseResponse<Long> courseAdd(@RequestBody CourseAddRequest courseAddRequest, HttpServletRequest request) {
        User loginUser = userService.getLoginUser(request);
        if (loginUser.getUserRole().equals(UserRoleEnum.USER.getValue())) {
            throw new BusinessException(ErrorCode.NO_AUTH_ERROR, "学生无权操作");
        }
        ThrowUtils.throwIf(courseAddRequest == null, ErrorCode.PARAMS_ERROR);
        Course course = new Course();
        BeanUtils.copyProperties(courseAddRequest, course);
        course.setCreateTime(new Date());
        course.setTeacherId(loginUser.getId());
        if (course.getStatus().equals(CourseStatusEnum.PUBLISHED.getValue())) {
            course.setPublishTime(new Date());
        }
        boolean result = courseService.save(course);
        ThrowUtils.throwIf(!result, ErrorCode.OPERATION_ERROR);
        return ResultUtils.success(course.getId());
    }

    /**
     * 根据 id 获取课程
     */
    @GetMapping("/get")
    public BaseResponse<Course> getCourseById(long id, HttpServletRequest request) {
        ThrowUtils.throwIf(id <= 0, ErrorCode.PARAMS_ERROR);
        Course course = courseService.getById(id);
        ThrowUtils.throwIf(course == null, ErrorCode.NOT_FOUND_ERROR);
        return ResultUtils.success(course);
    }

    /**
     * 根据 id 获取包装类
     */
    @GetMapping("/get/vo")
    public BaseResponse<CourseVO> getCourseVOById(long id, HttpServletRequest request) {
        BaseResponse<Course> response = getCourseById(id, null);
        Course course = response.getData();
        return ResultUtils.success(courseService.getCourseVO(course));
    }

    /**
     * 删除课程
     */
    @PostMapping("/delete")
    public BaseResponse<Boolean> courseDelete(@RequestBody DeleteRequest deleteRequest) {
        if (deleteRequest.getId() <= 0 || deleteRequest == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        boolean result = courseService.removeById(deleteRequest.getId());
        return ResultUtils.success(result);
    }

    /**
     * 更新课程
     */
    @PostMapping("/update")
    public BaseResponse<Boolean> courseUpdate(@RequestBody CourseUpdateRequest courseUpdateRequest, HttpServletRequest request) {
        User loginUser = userService.getLoginUser(request);
        if (loginUser.getUserRole().equals(UserRoleEnum.USER.getValue())) {
            throw new BusinessException(ErrorCode.NO_AUTH_ERROR, "学生无权操作");
        }
        ThrowUtils.throwIf(courseUpdateRequest == null || courseUpdateRequest.getId() == null
                , ErrorCode.PARAMS_ERROR);
        Course course = new Course();
        BeanUtils.copyProperties(courseUpdateRequest, course);
        course.setEditTime(new Date());
        if (course.getStatus().equals(CourseStatusEnum.PUBLISHED.getValue())) {
            course.setPublishTime(new Date());
        }
        boolean result = courseService.updateById(course);
        ThrowUtils.throwIf(!result, ErrorCode.OPERATION_ERROR);
        return ResultUtils.success(true);
    }

    /**
     * 分页获取课程封装列表
     */
    @PostMapping("/list/page/vo")
    public BaseResponse<Page<CourseVO>> listCourseVOByPage(@RequestBody CourseQueryRequest courseQueryRequest, HttpServletRequest request) {
        ThrowUtils.throwIf(courseQueryRequest == null, ErrorCode.PARAMS_ERROR);
        long current = courseQueryRequest.getCurrent();
        long pageSize = courseQueryRequest.getPageSize();
        Page<Course> coursePage = courseService.page(new Page<>(current, pageSize)
                , courseService.getQueryWrapper(courseQueryRequest));
        Page<CourseVO> courseVOPage = new Page<>(current, pageSize, coursePage.getTotal());
        List<CourseVO> courseVOList = courseService.getCourseVoList(coursePage.getRecords());
        courseVOPage.setRecords(courseVOList);
        return ResultUtils.success(courseVOPage);
    }

    /**
     * 发布课程 （学生无权操作）
     */
    @PostMapping("/publish")
    public BaseResponse<Boolean> coursePublish(@RequestBody CoursePublishRequest coursePublishRequest, HttpServletRequest request) {
        User loginUser = userService.getLoginUser(request);
        if (loginUser.getUserRole().equals(UserRoleEnum.USER.getValue())) {
            throw new BusinessException(ErrorCode.NO_AUTH_ERROR, "学生无权操作");
        }
        Long id = coursePublishRequest.getId();
        String status = coursePublishRequest.getStatus();
        ThrowUtils.throwIf(id == null || id <= 0, ErrorCode.PARAMS_ERROR);
        Course oldCourse = courseService.getById(id);
        ThrowUtils.throwIf(oldCourse == null, ErrorCode.NOT_FOUND_ERROR);
        oldCourse.setStatus(status);
        oldCourse.setPublishTime(new Date());
        boolean result = courseService.updateById(oldCourse);
        return ResultUtils.success(result);
    }
}