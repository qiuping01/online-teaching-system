package com.ping.edusys.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ping.edusys.model.entity.User;
import com.ping.edusys.service.UserService;
import com.ping.edusys.mapper.UserMapper;
import org.springframework.stereotype.Service;

/**
* @author 21877
* @description 针对表【user(用户)】的数据库操作Service实现
* @createDate 2026-03-27 14:42:17
*/
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService{

}




