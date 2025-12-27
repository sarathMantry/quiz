package com.test.quiz.dto;

import lombok.Data;

import java.util.List;

@Data
public class QuestionRequest {

    public Long quizId;
    public String type; // MCQ, TRUE_FALSE, TEXT
    public String questionText;
    public String correctAnswer;
    public Integer score;
    public List<OptionDTO> options;
}
