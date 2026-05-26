package com.Leaderboard.leaderboard_service.repository;

import com.Leaderboard.leaderboard_service.model.Score;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScoreRepository extends JpaRepository<Score,Long> {
}
