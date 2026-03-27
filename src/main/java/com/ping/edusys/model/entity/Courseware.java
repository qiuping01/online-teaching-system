package com.ping.edusys.model.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 课件
 * @TableName courseware
 */
@TableName(value ="courseware")
@Data
public class Courseware implements Serializable {
    /**
     * id
     */
    @TableId(type = IdType.ASSIGN_ID)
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

    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 是否删除
     */
    @TableLogic
    private Integer isDelete;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}