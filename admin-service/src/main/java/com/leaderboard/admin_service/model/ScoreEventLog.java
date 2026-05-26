package com.leaderboard.admin_service.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class ScoreEventLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    private int points;

    private LocalDateTime createdAt;

    public ScoreEventLog() {
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public int getPoints() {
        return points;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPoints(int points) {
        this.points = points;
    }
}