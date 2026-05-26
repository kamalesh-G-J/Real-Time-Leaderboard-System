package com.leaderboard.auth_service.dto;

import lombok.Data;


public class LoginRequest {

    private String username;
    private String password;
    public String getUsername() { return username; }
    public String getPassword() { return password; }
}