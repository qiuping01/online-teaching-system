-- 创建库
create database if not exists edu_sys;

-- 切换库
use edu_sys;

-- 用户表
create table if not exists user
(
    id           bigint auto_increment comment 'id' primary key,
    userAccount  varchar(256)                           not null comment '账号',
    userPassword varchar(512)                           not null comment '密码',
    userName     varchar(256)                           null comment '用户昵称',
    userAvatar   varchar(1024)                          null comment '用户头像',
    userProfile  varchar(512)                           null comment '用户简介',
    userRole     varchar(256) default 'user'            not null comment '用户角色：user/admin/teacher',
    editTime     datetime     default CURRENT_TIMESTAMP not null comment '编辑时间',
    createTime   datetime     default CURRENT_TIMESTAMP not null comment '创建时间',
    updateTime   datetime     default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '更新时间',
    isDelete     tinyint      default 0                 not null comment '是否删除',
    isRegister   tinyint      default 0                 not null comment '是否批准注册',
    reviewTime   datetime     default CURRENT_TIMESTAMP not null comment '审批时间',
    reviewUserId BIGINT                                 null comment '审批人 id',
    UNIQUE KEY uk_userAccount (userAccount),
    INDEX idx_userName (userName),
    INDEX idx_isRegister (isRegister)
) comment '用户' collate = utf8mb4_unicode_ci;

-- 课程表
CREATE TABLE IF NOT EXISTS course
(
    id           BIGINT AUTO_INCREMENT COMMENT 'id' PRIMARY KEY,
    name         VARCHAR(128)                          NOT NULL COMMENT '课程名称',
    introduction VARCHAR(512)                          NULL COMMENT '课程简介',
    category     VARCHAR(64)                           NULL COMMENT '课程分类',
    teacherId    BIGINT                                NOT NULL COMMENT '授课教师 id，关联 user.id',
    status       VARCHAR(32) DEFAULT 'draft'           NOT NULL COMMENT '状态：draft/published',
    publishTime  DATETIME                              NULL COMMENT '发布时间',
    createTime   DATETIME    DEFAULT CURRENT_TIMESTAMP NOT NULL COMMENT '创建时间',
    editTime     DATETIME    DEFAULT CURRENT_TIMESTAMP NOT NULL COMMENT '编辑时间',
    updateTime   DATETIME    DEFAULT CURRENT_TIMESTAMP NOT NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    isDelete     TINYINT     DEFAULT 0                 NOT NULL COMMENT '是否删除',
    INDEX idx_name (name),
    INDEX idx_category (category),
    INDEX idx_teacherId (teacherId),
    FULLTEXT idx_introduction (introduction) -- 替代普通索引，支持中文需加 ngram parser
) COMMENT '课程' COLLATE = utf8mb4_unicode_ci;

-- 课件表
CREATE TABLE IF NOT EXISTS courseware
(
    id           BIGINT AUTO_INCREMENT COMMENT 'id' PRIMARY KEY,
    courseId     BIGINT                             NOT NULL COMMENT '所属课程 id',
    title        VARCHAR(256)                       NOT NULL COMMENT '课件标题（如 第一章讲义）',
    fileUrl      VARCHAR(512)                       NOT NULL COMMENT '课件存储路径',
    fileName     VARCHAR(256)                       NOT NULL COMMENT '课件原始文件名',
    fileSize     BIGINT                             NOT NULL COMMENT '文件大小（字节）',
    fileType     VARCHAR(64)                        NOT NULL COMMENT '文件类型（pdf/ppt/video等）',
    uploadUserId BIGINT                             NOT NULL COMMENT '审批人 id',
    downloadCnt  INT      DEFAULT 0                 NOT NULL COMMENT '下载次数',
    createTime   DATETIME DEFAULT CURRENT_TIMESTAMP NOT NULL COMMENT '上传时间',
    updateTime   DATETIME DEFAULT CURRENT_TIMESTAMP NOT NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    isDelete     TINYINT  DEFAULT 0                 NOT NULL COMMENT '是否删除',
    INDEX idx_courseId (courseId),
    INDEX idx_uploadUserId (uploadUserId),
    INDEX idx_downloadCnt (downloadCnt)
) COMMENT '课件' COLLATE = utf8mb4_unicode_ci;

ALTER TABLE `user`
    MODIFY COLUMN `reviewUserId` BIGINT NULL COMMENT '审核人ID';