package com.leaderboard.admin_service.event;

public class ScoreUpdatedEvent {
    private String username;
    private int points;

    public ScoreUpdatedEvent() {
    }

    public ScoreUpdatedEvent(String username, int points) {
        this.username = username;
        this.points = points;
    }

    public String getUsername() {
        return username;
    }

    public int getPoints() {
        return points;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPoints(int points) {
        this.points = points;
    }
}
