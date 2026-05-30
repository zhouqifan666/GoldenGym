package com.goldengym;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * GoldenGYM健身打卡系统启动类
 */
@SpringBootApplication
@MapperScan("com.goldengym.mapper")
public class GoldenGymApplication {
    /** 应用入口，启动Spring Boot项目 */
    public static void main(String[] args) {
        SpringApplication.run(GoldenGymApplication.class, args);
    }
}
