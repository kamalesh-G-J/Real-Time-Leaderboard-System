package com.leaderboard.admin_service.service;

import com.leaderboard.admin_service.model.ScoreEventLog;
import com.leaderboard.admin_service.repository.ScoreEventRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminAnalyticsService {
    private final ScoreEventRepository repository;

    public AdminAnalyticsService(ScoreEventRepository repository) {
        this.repository = repository;
    }

    public long totalEvents() {
        return repository.count();
    }

    public List<Object[]> topPlayers() {
        return repository.getTopPlayers();
    }

    public List<ScoreEventLog> userHistory(String username) {
        return repository.findByUsername(username);
    }
}
