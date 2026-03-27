package com.ping.edusys.model.vo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 课件视图
 */
@Data
public class CoursewareVO implements Serializable {

    /**
     * id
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

    /**
     * 审批人 id
     */
    private Long uploadUserId;

    /**
     * 下载次数
     */
    private Integer downloadCnt;

    /**
     * 上传时间
     */
    private Date createTime;

    private static final long serialVersionUID = 1L;
}