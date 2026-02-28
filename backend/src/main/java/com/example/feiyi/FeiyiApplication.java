package com.example.feiyi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.mybatis.spring.annotation.MapperScan;

@SpringBootApplication
@MapperScan(basePackages = "com.example.feiyi.mapper")
public class FeiyiApplication {
    public static void main(String[] args) {
        SpringApplication.run(FeiyiApplication.class, args);
    }
}