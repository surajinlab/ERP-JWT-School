package com.example.auth.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class UserController {

    @GetMapping("/admin/dashboard")
    public String admin() {
        return "Welcome Admin";
    }

    @GetMapping("/student/dashboard")
    public String student() {
        return "Welcome Student";
    }

    @GetMapping("/teacher/dashboard")
    public String teacher() {
        return "Welcome Teacher";
    }

    @GetMapping("/profile")
    public String profile() {
        return "Welcome to your profile";
    }
}