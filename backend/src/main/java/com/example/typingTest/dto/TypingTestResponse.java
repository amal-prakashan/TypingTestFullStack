package com.example.typingTest.dto;

import java.time.LocalDateTime;

public class TypingTestResponse {

    private Long id;
    private double wpm;
    private double accuracy;
    private int errors;
    private int duration;
    private LocalDateTime createdAt;

    public TypingTestResponse(Long id, double wpm,
                              double accuracy, int errors,
                              int duration, LocalDateTime createdAt) {
        this.id = id;
        this.wpm = wpm;
        this.accuracy = accuracy;
        this.errors = errors;
        this.duration = duration;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public double getWpm() {
        return wpm;
    }

    public double getAccuracy() {
        return accuracy;
    }

    public int getErrors() {
        return errors;
    }

    public int getDuration() {
        return duration;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
