package com.ping.edusys.model.dto.courseware;

import lombok.Data;

import java.io.Serializable;

@Data
public class CoursewareUpdateRequest implements Serializable {

    private static final long serialVersionUID = 1;

    /**
     * 课件 id
     */
    private Long id;

    /**
     * 所属课程 id
     */
    private Long courseId;

    /**
     * 课件标题（如 第一章讲义）
     */
    private String title;

    /**
     * 课件存储路径
     */
    private String fileUrl;

    /**
     * 课件原始文件名
     */
    private String fileName;

    /**
     * 文件大小（字节）
     */
    private Long fileSize;

    /**
     * 文件类型（pdf/ppt/video等）
     */
    private String fileType;
}
