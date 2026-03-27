package com.ping.edusys.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.ping.edusys.model.dto.user.UserApproveRequest;
import com.ping.edusys.model.dto.user.UserQueryRequest;
import com.ping.edusys.model.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ping.edusys.model.vo.LoginUserVO;
import com.ping.edusys.model.vo.UserVO;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

public interface UserService extends IService<User> {

    /**
     * 用户注册
     *
     * @param userAccount   用户账户
     * @param userPassword  用户密码
     * @param checkPassword 校验密码
     * @return 用户ID
     */
    long userRegister(String userAccount, String userPassword,
                      String checkPassword, String userRole);

    /**
     * 用户登录
     *
     * @param userAccount  用户账户
     * @param userPassword 用户密码
     * @param request      Http请求
     * @return 脱敏后的用户信息
     */
    LoginUserVO userLogin(String userAccount, String userPassword,
                          HttpServletRequest request);

    /**
     * 获得脱敏后的用户信息
     *
     * @param user 用户
     * @return 脱敏后的用户
     */
    UserVO getUserVO(User user);

    /**
     * 获得脱敏后的用户信息列表
     *
     * @param userList 用户列表
     * @return 脱敏后的用户列表
     */
    List<UserVO> getUserVoList(List<User> userList);

    /**
     * 获取加密后的密码
     *
     * @param userPassword 用户密码
     * @return 加密后的密码
     */
    String getEncryptPassword(String userPassword);

    /**
     * 获取当前的登录用户
     *
     * @param request HTTP请求对象
     * @return 登录用户
     */
    User getLoginUser(HttpServletRequest request);

    /**
     * 获得脱敏后的登录用户信息
     *
     * @param user 当前用户
     * @return 脱敏后的用户
     */
    LoginUserVO getLoginUserVO(User user);

    /**
     * 用户注销
     *
     * @param request HTTP请求对象
     * @return 注销结果
     */
    boolean userLogout(HttpServletRequest request);

    /**
     * 构建用户查询条件包装器
     * 将前端查询请求转换为MyBatis Plus的查询条件
     *
     * @param userQueryRequest 用户查询请求，包含查询条件和分页参数
     * @return MyBatis Plus查询条件包装器，用于数据库查询
     */
    QueryWrapper<User> getQueryWrapper(UserQueryRequest userQueryRequest);

    /**
     * 判断当前用户是否为管理员
     *
     * @param loginUser 当前登录用户
     * @return 如果当前用户是管理员，则返回true，否则返回false
     */
    boolean isAdmin(User loginUser);

    /**
     * 批准注册
     *
     * @param userApproveRequest 用户批准请求，包含用户ID和批准状态
     * @param loginUser          当前登录用户
     * @return 批准结果
     */
    boolean approveRegister(UserApproveRequest userApproveRequest, User loginUser);

}
