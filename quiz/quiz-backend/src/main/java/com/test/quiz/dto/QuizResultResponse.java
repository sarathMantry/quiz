package com.test.quiz.dto;

import lombok.Data;

@Data
public class QuizResultResponse {

    public Long attemptId;
    public Integer totalScore;
    public Integer obtainedScore;

    public QuizResultResponse(Long attemptId, Integer totalScore, Integer obtainedScore) {
        this.attemptId = attemptId;
        this.totalScore = totalScore;
        this.obtainedScore = obtainedScore;
    }
}
