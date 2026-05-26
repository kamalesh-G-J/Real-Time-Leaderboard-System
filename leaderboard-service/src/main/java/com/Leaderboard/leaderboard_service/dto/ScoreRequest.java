package com.Leaderboard.leaderboard_service.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class ScoreRequest {

    @NotBlank(message = "Username is required")
    private String username;

    @Min(value = 1, message = "Points must be greater than 0")
    private int points;

    public ScoreRequest() {}

    public ScoreRequest(String username, int points) {
        this.username = username;
        this.points = points;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }
}
