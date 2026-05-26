package com.leaderboard.auth_service.controller;

import com.leaderboard.auth_service.dto.LoginRequest;
import com.leaderboard.auth_service.dto.RegisterRequest;
import com.leaderboard.auth_service.model.User;
import com.leaderboard.auth_service.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    @Autowired
    UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody RegisterRequest request) {
        return userService.register(request);
    }
    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        return userService.login(request);
    }
    @GetMapping("/test")
    public String test() {
        return "JWT Working!";
    }
    @GetMapping("/admin-test")
    @PreAuthorize("hasRole('ADMIN')")
    public String adminOnly() {
        return "Admin Access Granted";
    }



}
