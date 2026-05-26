package com.Leaderboard.leaderboard_service.event;

public class ScoreUpdatedEvent {
    private String username;
    private int points;

    public ScoreUpdatedEvent() {}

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
}
