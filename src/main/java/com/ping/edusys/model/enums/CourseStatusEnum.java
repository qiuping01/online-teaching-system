package com.ping.edusys.model.enums;

import cn.hutool.core.util.ObjUtil;
import lombok.Getter;

/**
 * 课程状态枚举
 */
@Getter
public enum CourseStatusEnum {

    PUBLISHED("已发布", "published"),
    DRAFT("草稿", "draft");


    private final String text;

    private final String value;

    CourseStatusEnum(String text, String value) {
        this.text = text;
        this.value = value;
    }

    /**
     * 根据 value 获取枚举
     *
     * @param value 枚举值的 value
     * @return 枚举值
     */
    public static CourseStatusEnum getEnumByValue(String value) {
        if (ObjUtil.isEmpty(value)) {
            return null;
        }
        for (CourseStatusEnum userRoleEnum : CourseStatusEnum.values()) {
            if (userRoleEnum.value.equals(value)) {
                return userRoleEnum;
            }
        }
        return null;
    }
}
