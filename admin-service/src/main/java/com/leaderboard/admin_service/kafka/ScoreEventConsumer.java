package com.leaderboard.admin_service.kafka;

import com.leaderboard.admin_service.event.ScoreUpdatedEvent;
import com.leaderboard.admin_service.model.ScoreEventLog;
import com.leaderboard.admin_service.repository.ScoreEventRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ScoreEventConsumer {

    private final ScoreEventRepository repository;

    public ScoreEventConsumer(ScoreEventRepository repository) {
        this.repository = repository;
    }

    @KafkaListener(topics = "score-events", groupId = "admin-group")
    public void consume(ScoreUpdatedEvent event) {

        System.out.println("Score received: "
                + event.getUsername()
                + " -> "
                + event.getPoints());

        // create log object
        ScoreEventLog log = new ScoreEventLog();
        log.setUsername(event.getUsername());
        log.setPoints(event.getPoints());

        // save to database
        repository.save(log);

        System.out.println("Score event saved to DB");
    }
}