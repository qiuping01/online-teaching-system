package com.ping.edusys.model.dto.course;

import com.ping.edusys.common.PageRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * 课程添加请求
 */
@Data
public class CourseAddRequest implements Serializable {

    private static final long serialVersionUID = 1;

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
     * 状态：draft/published
     */
    private String status;
}
