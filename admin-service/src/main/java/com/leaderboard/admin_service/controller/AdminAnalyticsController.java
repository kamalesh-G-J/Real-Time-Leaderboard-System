package com.leaderboard.admin_service.controller;

import com.leaderboard.admin_service.model.ScoreEventLog;
import com.leaderboard.admin_service.service.AdminAnalyticsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminAnalyticsController {
    private final AdminAnalyticsService service;

    public AdminAnalyticsController(AdminAnalyticsService service) {
        this.service = service;
    }

    @GetMapping("/total-events")
    public long totalEvents() {
        return service.totalEvents();
    }

    @GetMapping("/top-players")
    public List<Object[]> topPlayers() {
        return service.topPlayers();
    }

    @GetMapping("/user-history/{username}")
    public List<ScoreEventLog> userHistory(@PathVariable String username) {
        return service.userHistory(username);
    }
}
