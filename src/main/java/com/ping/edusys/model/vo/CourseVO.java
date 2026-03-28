package com.ping.edusys.model.vo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 课程视图
 */
@Data
public class CourseVO implements Serializable {

    /**
     * id
     */
    private Long id;

    /**
     * 课程名称
     */
    private String name;

    /**
     * 课程简介
     */
    private String introduction;

    /**
     * 课程分类
     */
    private String category;

    /**
     * 授课教师 id，关联 user.id
     */
    private Long teacherId;

    /**
     * 状态：draft/published
     */
    private String status;

    /**
     * 发布时间
     */
    private Date publishTime;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 编辑时间
     */
    private Date editTime;

    /**
     * 教师
     */
    private UserVO userVO;

    /**
     * 课件
     */
    private List<CoursewareVO> coursewareVOList;

    private static final long serialVersionUID = 1L;
}