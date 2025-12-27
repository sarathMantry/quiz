package com.test.quiz.dto;

import lombok.Data;

@Data
public class QuizResponse {

    private Long id;
    private String title;
    private String description;
    private String status;

    public QuizResponse(Long id, String title, String description, String status) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
    }

    // getters
}
