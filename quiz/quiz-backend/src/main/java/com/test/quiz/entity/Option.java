package com.test.quiz.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "option_table")
@Data
public class Option {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "question_id")
    private Question question;

    private String optionText;

    // getters and setters
}
