package com.ayao.ai.constants;

import com.fasterxml.jackson.annotation.JsonValue;

public enum SessionType {

    CHAT("chat"),
    SERVICE("service"),
    PDF("pdf"),
    ;

    private final String key;         // 存储键

    SessionType(String key) {
        this.key = key;
    }

    @JsonValue // 序列化后返回前端
    public String getKey() {
        return key;
    }

}
