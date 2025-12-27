package com.test.quiz.dto;

import lombok.Data;

@Data
public class AnswerRequest {
    public Long questionId;
    public String answer;
}
