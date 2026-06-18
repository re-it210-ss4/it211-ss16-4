package com.it211_ss16_04.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class TestController {

    @GetMapping("/public/hello")
    public String publicApi() {
        return "PUBLIC OK";
    }

    @GetMapping("/user/hello")
    public String userApi() {
        return "USER OK";
    }

    @GetMapping("/admin/hello")
    public String adminApi() {
        return "ADMIN OK";
    }
}