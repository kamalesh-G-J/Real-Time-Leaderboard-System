package com.Leaderboard.leaderboard_service.service;

import com.Leaderboard.leaderboard_service.event.ScoreUpdatedEvent;
import com.Leaderboard.leaderboard_service.exception.RateLimitException;
import com.Leaderboard.leaderboard_service.kafka.ScoreProducer;
import com.Leaderboard.leaderboard_service.model.Score;
import com.Leaderboard.leaderboard_service.repository.ScoreRepository;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ZSetOperations;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class ScoreService {

    private final ScoreRepository scoreRepository;
    private final StringRedisTemplate redisTemplate;
    private final ScoreProducer scoreProducer;
    private final RateLimitService rateLimitService;

    // Redis keys (recommended practice)
    private static final String GLOBAL = "leaderboard:global";
    private static final String DAILY = "leaderboard:daily";
    private static final String WEEKLY = "leaderboard:weekly";

    public ScoreService(
            ScoreRepository scoreRepository,
            StringRedisTemplate redisTemplate,
            ScoreProducer scoreProducer,
            RateLimitService rateLimitService
    ) {
        this.scoreRepository = scoreRepository;
        this.redisTemplate = redisTemplate;
        this.scoreProducer = scoreProducer;
        this.rateLimitService = rateLimitService;
    }

    public void submitScore(String username, int points) {

        // Rate limiting check
        if (!rateLimitService.isAllowed(username)) {
            throw new RateLimitException("Too many requests. Try again later.");
        }

        // Save score to MySQL
        Score score = new Score(username, points);
        scoreRepository.save(score);

        // Update Redis leaderboards
        redisTemplate.opsForZSet().incrementScore(GLOBAL, username, points);
        redisTemplate.opsForZSet().incrementScore(DAILY, username, points);
        redisTemplate.opsForZSet().incrementScore(WEEKLY, username, points);

        // Send Kafka event
        ScoreUpdatedEvent event = new ScoreUpdatedEvent(username, points);
        scoreProducer.publishScoreEvent(event);
    }

    // Get top players from global leaderboard
    public Set<ZSetOperations.TypedTuple<String>> getTopPlayers(int limit) {
        return redisTemplate.opsForZSet()
                .reverseRangeWithScores(GLOBAL, 0, limit - 1);
    }
    public Long getPlayerRank(String username) {

        Long rank = redisTemplate.opsForZSet()
                .reverseRank("leaderboard:global", username);

        if (rank == null) {
            return null; // user not found
        }

        return rank + 1; // convert 0-based → 1-based rank
    }
}