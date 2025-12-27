package com.test.quiz.controller;

import com.test.quiz.dto.QuestionRequest;
import com.test.quiz.dto.QuestionResponse;
import com.test.quiz.service.QuestionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    // ADMIN: Add question to quiz
    @PostMapping("/admin/questions")
    public ResponseEntity<Void> createQuestion(
            @RequestBody QuestionRequest request) {

        Long adminId = 1L; // Extract from JWT later
        questionService.createQuestion(request, adminId);
        return ResponseEntity.ok().build();
    }

    // USER: Get questions for a quiz
    @GetMapping("/quizzes/{quizId}/questions")
    public ResponseEntity<List<QuestionResponse>> getQuestions(
            @PathVariable Long quizId) {

        return ResponseEntity.ok(
                questionService.getQuestionsByQuiz(quizId));
    }

    // ADMIN: Delete question
    @DeleteMapping("/admin/questions/{id}")
    public ResponseEntity<Void> deleteQuestion(@PathVariable Long id) {

        Long adminId = 1L; // Extract from JWT later
        questionService.deleteQuestion(id, adminId);
        return ResponseEntity.noContent().build();
    }
}
