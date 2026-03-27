package com.ping.edusys.model.dto.user;

import lombok.Data;

import java.io.Serializable;

/**
 * 批准注册请求
 */
@Data
public class UserApproveRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 用户 id
     */
    private Long id;

    /**
     * 是否批准注册
     */
    private Integer isRegister;
}
