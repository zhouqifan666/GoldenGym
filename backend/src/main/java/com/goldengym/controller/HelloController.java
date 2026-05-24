package com.goldengym.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 健康检查控制器，用于验证后端服务是否正常运行
 */
@RestController
@RequestMapping("/api")
public class HelloController {

    /** 返回问候信息，用于测试服务连通性 */
    @GetMapping("/hello")
    public String hello() {
        return "Hello, ClockIn GOLDEN GYM!";
    }

}