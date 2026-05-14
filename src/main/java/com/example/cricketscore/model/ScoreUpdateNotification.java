package com.example.cricketscore.model;

public class ScoreUpdateNotification {
    private String message;
    private String eventType;

    public ScoreUpdateNotification() {}

    public ScoreUpdateNotification(String message, String eventType) {
        this.message = message;
        this.eventType = eventType;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }
}
