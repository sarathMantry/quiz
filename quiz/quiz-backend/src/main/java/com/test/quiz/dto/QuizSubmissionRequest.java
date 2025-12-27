package com.test.quiz.dto;

import lombok.Data;

import java.util.List;

@Data
public class QuizSubmissionRequest {

    public Long quizId;
    public List<AnswerRequest> answers;
}
