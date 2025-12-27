package com.test.quiz.dto;

import lombok.Data;

import java.time.LocalDateTime;


@Data
public class UserResultResponse {

    public Long quizId;
    public Integer totalScore;
    public Integer obtainedScore;
    public LocalDateTime attemptedAt;

    public UserResultResponse(Long quizId, Integer totalScore,
                              Integer obtainedScore, LocalDateTime attemptedAt) {
        this.quizId = quizId;
        this.totalScore = totalScore;
        this.obtainedScore = obtainedScore;
        this.attemptedAt = attemptedAt;
    }
}
