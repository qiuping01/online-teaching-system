package com.ping.edusys.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ping.edusys.exception.BusinessException;
import com.ping.edusys.exception.ErrorCode;
import com.ping.edusys.model.dto.courseware.CoursewareQueryRequest;
import com.ping.edusys.model.entity.Courseware;
import com.ping.edusys.model.vo.CoursewareVO;
import com.ping.edusys.service.CoursewareService;
import com.ping.edusys.mapper.CoursewareMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CoursewareServiceImpl extends ServiceImpl<CoursewareMapper, Courseware>
    implements CoursewareService{

    /**
     * 获取课件视图
     *
     * @param courseware 课件
     * @return
     */
    @Override
    public CoursewareVO getCoursewareVO(Courseware courseware) {
        if (courseware == null) {
            return null;
        }
        CoursewareVO coursewareVO = new CoursewareVO();
        BeanUtils.copyProperties(courseware, coursewareVO);
        return coursewareVO;
    }

    /**
     * 获取课件视图列表
     *
     * @param coursewareList 课件列表
     * @return
     */
    @Override
    public List<CoursewareVO> getCoursewareVOList(List<Courseware> coursewareList) {
        if (CollUtil.isEmpty(coursewareList)) {
            return Collections.emptyList();
        }
        return coursewareList.stream()
                .map(this::getCoursewareVO)
                .collect(Collectors.toList());
    }

    /**
     * 获取查询条件
     *
     * @param coursewareQueryRequest 课件查询请求
     * @return
     */
    @Override
    public QueryWrapper<Courseware> getQueryWrapper(CoursewareQueryRequest coursewareQueryRequest) {
        if (coursewareQueryRequest == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "请求参数为空");
        }
        Long id = coursewareQueryRequest.getId();
        Long courseId = coursewareQueryRequest.getCourseId();
        String title = coursewareQueryRequest.getTitle();
        String fileUrl = coursewareQueryRequest.getFileUrl();
        String fileName = coursewareQueryRequest.getFileName();
        Long fileSize = coursewareQueryRequest.getFileSize();
        String fileType = coursewareQueryRequest.getFileType();
        String sortField = coursewareQueryRequest.getSortField();
        String sortOrder = coursewareQueryRequest.getSortOrder();
        QueryWrapper<Courseware> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq(ObjUtil.isNotNull(id), "id", id);
        queryWrapper.eq(ObjUtil.isNotNull(courseId), "courseId", courseId);
        queryWrapper.like(ObjUtil.isNotNull(title), "title", title);
        queryWrapper.like(ObjUtil.isNotNull(fileUrl), "fileUrl", fileUrl);
        queryWrapper.like(ObjUtil.isNotNull(fileName), "fileName", fileName);
        queryWrapper.eq(ObjUtil.isNotNull(fileSize), "fileSize", fileSize);
        queryWrapper.eq(ObjUtil.isNotNull(fileType), "fileType", fileType);
        queryWrapper.orderBy(StrUtil.isNotBlank(sortField), sortOrder.equals("ascend"), sortField);
        return queryWrapper;
    }
}




