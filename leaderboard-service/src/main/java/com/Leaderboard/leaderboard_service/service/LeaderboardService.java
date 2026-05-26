package com.Leaderboard.leaderboard_service.service;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ZSetOperations;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

@Service
public class LeaderboardService {
    private final StringRedisTemplate redisTemplate;

    public LeaderboardService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public Map<String, Double> getTopPlayers(int limit) {

        Set<ZSetOperations.TypedTuple<String>> results =
                redisTemplate.opsForZSet()
                        .reverseRangeWithScores("leaderboard:global", 0, limit - 1);

        Map<String, Double> leaderboard = new LinkedHashMap<>();

        if (results != null) {
            for (ZSetOperations.TypedTuple<String> entry : results) {
                leaderboard.put(entry.getValue(), entry.getScore());
            }
        }

        return leaderboard;
    }
    public Map<String, Object> getPlayerRank(String username) {

        Long rank = redisTemplate.opsForZSet()
                .reverseRank("leaderboard:global", username);

        Double score = redisTemplate.opsForZSet()
                .score("leaderboard:global", username);

        Map<String, Object> result = new LinkedHashMap<>();

        result.put("username", username);

        if(rank != null){
            result.put("rank", rank + 1);
        }else{
            result.put("rank", "not found");
        }

        result.put("score", score);

        return result;
    }
    public Set<ZSetOperations.TypedTuple<String>> getLeaderboard(String type, int limit) {

        String key = "leaderboard:" + type;

        return redisTemplate.opsForZSet()
                .reverseRangeWithScores(key, 0, limit - 1);
    }
}
