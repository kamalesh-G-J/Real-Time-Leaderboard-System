package com.leaderboard.admin_service.repository;

import com.leaderboard.admin_service.model.ScoreEventLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ScoreEventRepository extends JpaRepository<ScoreEventLog,Long> {
    long count();

    @Query("SELECT s.username,SUM(s.points) FROM ScoreEventLog s GROUP BY s.username ORDER BY SUM(s.points) DESC")
    List<Object[]> getTopPlayers();

    List<ScoreEventLog> findByUsername(String username);


}
