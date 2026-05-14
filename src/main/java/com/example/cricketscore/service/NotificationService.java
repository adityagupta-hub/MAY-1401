package com.example.cricketscore.service;

import com.example.cricketscore.model.ScoreUpdateNotification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    public void sendScoreUpdate(String message, String eventType) {
        ScoreUpdateNotification notification = new ScoreUpdateNotification(message, eventType);
        messagingTemplate.convertAndSend("/topic/score-updates", notification);
    }
}
