package com.Leaderboard.leaderboard_service.controller;

import com.Leaderboard.leaderboard_service.service.LeaderboardService;
import org.springframework.data.redis.core.ZSetOperations;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/api/leaderboard")
public class LeaderboardController {
    private final LeaderboardService leaderboardService;

    public LeaderboardController(LeaderboardService leaderboardService) {
        this.leaderboardService = leaderboardService;
    }

    @GetMapping("/top")
    public Map<String, Double> topPlayers(@RequestParam(defaultValue = "10") int limit) {
        return leaderboardService.getTopPlayers(limit);
    }
    @GetMapping("/rank/{username}")
    public Map<String, Object> getRank(@PathVariable String username){
        return leaderboardService.getPlayerRank(username);
    }
    @GetMapping("/{type}")
    public Set<ZSetOperations.TypedTuple<String>> getLeaderboard(
            @PathVariable String type,
            @RequestParam(defaultValue = "10") int limit) {

        return leaderboardService.getLeaderboard(type, limit);
    }
}
