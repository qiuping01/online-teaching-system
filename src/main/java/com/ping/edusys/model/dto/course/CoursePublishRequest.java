package com.ping.edusys.model.dto.course;

import lombok.Data;

import java.io.Serializable;

/**
 * 课程发布请求
 */
@Data
public class CoursePublishRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 课程 id
     */
    private Long id;

    /**
     * 状态：draft/published
     */
    private String status;
}
