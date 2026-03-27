package com.ping.edusys.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ping.edusys.model.entity.Courseware;
import com.ping.edusys.service.CoursewareService;
import com.ping.edusys.mapper.CoursewareMapper;
import org.springframework.stereotype.Service;

@Service
public class CoursewareServiceImpl extends ServiceImpl<CoursewareMapper, Courseware>
    implements CoursewareService{

}




