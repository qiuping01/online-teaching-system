package com.ping.edusys.model.dto.course;

import com.ping.edusys.common.PageRequest;
import lombok.Data;

import java.io.Serializable;

/**
 * 课程更新请求
 */
@Data
public class CourseUpdateRequest extends PageRequest implements Serializable {

    private static final long serialVersionUID = 1;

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
     * 状态：draft/published
     */
    private String status;
}
