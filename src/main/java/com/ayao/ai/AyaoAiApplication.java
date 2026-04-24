package com.ayao.ai;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.ayao.ai.mapper")
public class AyaoAiApplication {

    public static void main(String[] args) {
        SpringApplication.run(AyaoAiApplication.class, args);
    }

}
