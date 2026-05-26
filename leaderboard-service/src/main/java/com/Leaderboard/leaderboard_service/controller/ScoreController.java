package com.Leaderboard.leaderboard_service.controller;

import com.Leaderboard.leaderboard_service.dto.ScoreRequest;
import com.Leaderboard.leaderboard_service.service.ScoreService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.ZSetOperations;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/score")
public class ScoreController {

    private final ScoreService scoreService;

    // Constructor Injection (correct way)
    public ScoreController(ScoreService scoreService) {
        this.scoreService = scoreService;
    }

    @PostMapping("/submit")
    public String submitScore(@Valid @RequestBody ScoreRequest request) {
        scoreService.submitScore(request.getUsername(), request.getPoints());
        return "Score submitted successfully";
    }
    @GetMapping("/top")
    public Set<ZSetOperations.TypedTuple<String>> getTopPlayers(@RequestParam int limit) {
        return scoreService.getTopPlayers(limit);
    }
    @GetMapping("/rank")
    public String getPlayerRank(@RequestParam String username) {

        Long rank = scoreService.getPlayerRank(username);

        if (rank == null) {
            return "User not found in leaderboard";
        }

        return "Rank of " + username + " is " + rank;
    }
}
