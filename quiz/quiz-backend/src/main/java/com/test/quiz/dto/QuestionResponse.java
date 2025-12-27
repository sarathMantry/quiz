package com.test.quiz.dto;

import lombok.Data;

import java.util.List;

@Data
public class QuestionResponse {

    public Long id;
    public String type;
    public String questionText;
    public Integer score;
    public List<String> options;

    public QuestionResponse(Long id, String type, String questionText,
                            Integer score, List<String> options) {
        this.id = id;
        this.type = type;
        this.questionText = questionText;
        this.score = score;
        this.options = options;
    }
}
