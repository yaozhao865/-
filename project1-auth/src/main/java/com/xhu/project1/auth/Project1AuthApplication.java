package com.xhu.project1.auth;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.xhu.project1.auth.domain.mapper")
public class Project1AuthApplication {

    public static void main(String[] args) {
        SpringApplication.run(Project1AuthApplication.class, args);
    }

}
