package com.test.quiz.dto;

public class QuizAdminResultResponse {

    public Long attemptId;
    public Long userId;
    public Integer totalScore;
    public Integer obtainedScore;

    public QuizAdminResultResponse(Long attemptId, Long userId,
                                   Integer totalScore, Integer obtainedScore) {
        this.attemptId = attemptId;
        this.userId = userId;
        this.totalScore = totalScore;
        this.obtainedScore = obtainedScore;
    }
}
