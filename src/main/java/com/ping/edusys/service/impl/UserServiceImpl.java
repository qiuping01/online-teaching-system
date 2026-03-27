package com.ping.edusys.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ping.edusys.model.entity.User;
import com.ping.edusys.service.UserService;
import com.ping.edusys.mapper.UserMapper;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService{

}




