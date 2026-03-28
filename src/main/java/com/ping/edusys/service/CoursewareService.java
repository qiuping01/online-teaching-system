package com.ping.edusys.service;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.ping.edusys.model.dto.courseware.CoursewareQueryRequest;
import com.ping.edusys.model.entity.Courseware;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ping.edusys.model.vo.CoursewareVO;

import java.util.List;

public interface CoursewareService extends IService<Courseware> {

    /**
     * 获取课件视图
     *
     * @param courseware 课件
     * @return
     */
    CoursewareVO getCoursewareVO(Courseware courseware);

    /**
     * 获取课件视图列表
     *
     * @param coursewareList 课件列表
     * @return
     */
    List<CoursewareVO> getCoursewareVOList(List<Courseware> coursewareList);

    /**
     * 获取查询条件
     *
     * @param coursewareQueryRequest 课件查询请求
     * @return
     */
    QueryWrapper<Courseware> getQueryWrapper(CoursewareQueryRequest coursewareQueryRequest);
}
