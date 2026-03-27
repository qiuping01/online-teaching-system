package com.ping.edusys.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ping.edusys.model.entity.Course;
import com.ping.edusys.service.CourseService;
import com.ping.edusys.mapper.CourseMapper;
import org.springframework.stereotype.Service;

/**
* @author 21877
* @description 针对表【course(课程)】的数据库操作Service实现
* @createDate 2026-03-27 14:41:32
*/
@Service
public class CourseServiceImpl extends ServiceImpl<CourseMapper, Course>
    implements CourseService{

}




