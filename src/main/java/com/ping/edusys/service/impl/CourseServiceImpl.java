package com.ping.edusys.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ping.edusys.exception.BusinessException;
import com.ping.edusys.exception.ErrorCode;
import com.ping.edusys.model.dto.course.CourseQueryRequest;
import com.ping.edusys.model.entity.Course;
import com.ping.edusys.model.entity.Courseware;
import com.ping.edusys.model.entity.User;
import com.ping.edusys.model.vo.CourseVO;
import com.ping.edusys.model.vo.CoursewareVO;
import com.ping.edusys.model.vo.UserVO;
import com.ping.edusys.service.CourseService;
import com.ping.edusys.mapper.CourseMapper;
import com.ping.edusys.service.CoursewareService;
import com.ping.edusys.service.UserService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseServiceImpl extends ServiceImpl<CourseMapper, Course>
    implements CourseService{

    @Resource
    private CoursewareService coursewareService;

    @Resource
    private UserService userService;

    /**
     * 构建课程查询条件包装器
     * 将前端查询请求转换为MyBatis Plus的查询条件
     *
     * @param courseQueryRequest 课程查询请求，包含查询条件和分页参数
     * @return MyBatis Plus查询条件包装器，用于数据库查询
     */
    @Override
    public QueryWrapper<Course> getQueryWrapper(CourseQueryRequest courseQueryRequest) {
        if (courseQueryRequest == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "请求参数为空");
        }
        Long id = courseQueryRequest.getId();
        String name = courseQueryRequest.getName();
        String introduction = courseQueryRequest.getIntroduction();
        String category = courseQueryRequest.getCategory();
        Long teacherId = courseQueryRequest.getTeacherId();
        String status = courseQueryRequest.getStatus();
        Date publishTime = courseQueryRequest.getPublishTime();
        Date createTime = courseQueryRequest.getCreateTime();
        Date editTime = courseQueryRequest.getEditTime();
        String sortField = courseQueryRequest.getSortField();
        String sortOrder = courseQueryRequest.getSortOrder();
        QueryWrapper<Course> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq(ObjUtil.isNotNull(id), "id", id);
        queryWrapper.eq(StrUtil.isNotBlank(name), "name", name);
        queryWrapper.like(StrUtil.isNotBlank(introduction), "introduction", introduction);
        queryWrapper.eq(StrUtil.isNotBlank(category), "category", category);
        queryWrapper.eq(ObjUtil.isNotNull(teacherId), "teacherId", teacherId);
        queryWrapper.eq(StrUtil.isNotBlank(status), "status", status);
        queryWrapper.ge(ObjUtil.isNotNull(publishTime), "publishTime", publishTime);
        queryWrapper.ge(ObjUtil.isNotNull(createTime), "createTime", createTime);
        queryWrapper.ge(ObjUtil.isNotNull(editTime), "editTime", editTime);
        queryWrapper.orderBy(StrUtil.isNotBlank(sortField), sortOrder.equals("ascend"), sortField);
        return queryWrapper;
    }

    /**
     * 获取课程视图
     *
     * @param course 课程实体
     * @return 课程视图
     */
    @Override
    public CourseVO getCourseVO(Course course) {
        if (course == null) {
            return null;
        }
        CourseVO courseVO = new CourseVO();
        BeanUtils.copyProperties(course, courseVO);
        // 关联课件
        List<CoursewareVO> coursewareVOList = this.getCoursewareByCourse(course);
        courseVO.setCoursewareVOList(coursewareVOList);
        // 关联教师
        User teacher = userService.getById(course.getTeacherId());
        UserVO userVO = userService.getUserVO(teacher);
        courseVO.setUserVO(userVO);
        return courseVO;
    }

    private List<CoursewareVO> getCoursewareByCourse(Course course) {
        if (course == null) {
            return null;
        }
        QueryWrapper<Courseware> coursewareQueryWrapper = new QueryWrapper<>();
        coursewareQueryWrapper.eq("courseId", course.getId());
        List<Courseware> coursewareList = coursewareService.list(coursewareQueryWrapper);
        return coursewareService.getCoursewareVOList(coursewareList);
    }

    /**
     * 获取课程视图列表
     *
     * @param courseList 课程实体列表
     * @return 课程视图列表
     */
    @Override
    public List<CourseVO> getCourseVoList(List<Course> courseList) {
        if (CollUtil.isEmpty(courseList)) {
            return Collections.emptyList();
        }
        return courseList.stream()
                .map(this::getCourseVO)
                .collect(Collectors.toList());
    }
}




