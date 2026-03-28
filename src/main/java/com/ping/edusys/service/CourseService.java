package com.ping.edusys.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.ping.edusys.model.dto.course.CourseQueryRequest;
import com.ping.edusys.model.entity.Course;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ping.edusys.model.entity.Course;
import com.ping.edusys.model.vo.CourseVO;

import java.util.List;

public interface CourseService extends IService<Course> {

    /**
     * 构建课程查询条件包装器
     * 将前端查询请求转换为MyBatis Plus的查询条件
     *
     * @param courseQueryRequest 课程查询请求，包含查询条件和分页参数
     * @return MyBatis Plus查询条件包装器，用于数据库查询
     */
    QueryWrapper<Course> getQueryWrapper(CourseQueryRequest courseQueryRequest);


    /**
     * 获取课程视图
     *
     * @param course 课程实体
     * @return 课程视图
     */
    CourseVO getCourseVO(Course course);

    /**
     * 获取课程视图列表
     *
     * @param courseList 课程实体列表
     * @return 课程视图列表
     */
    List<CourseVO> getCourseVoList(List<Course> courseList);
}
