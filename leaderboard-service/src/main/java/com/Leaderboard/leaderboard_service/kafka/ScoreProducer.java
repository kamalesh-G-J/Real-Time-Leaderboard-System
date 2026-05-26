package com.Leaderboard.leaderboard_service.kafka;

import com.Leaderboard.leaderboard_service.event.ScoreUpdatedEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class ScoreProducer {
    private final KafkaTemplate<String, ScoreUpdatedEvent> kafkaTemplate;

    public ScoreProducer(KafkaTemplate<String, ScoreUpdatedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishScoreEvent(ScoreUpdatedEvent event) {

        kafkaTemplate.send("score-events", event);
    }
}
