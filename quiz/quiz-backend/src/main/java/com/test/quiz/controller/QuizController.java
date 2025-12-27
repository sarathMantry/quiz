package com.test.quiz.controller;

import com.test.quiz.dto.QuizRequest;
import com.test.quiz.dto.QuizResponse;
import com.test.quiz.service.QuizService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class QuizController {

    private final QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    // ADMIN: Create quiz
    @PostMapping("/admin/quizzes")
    public ResponseEntity<QuizResponse> createQuiz(
            @RequestBody QuizRequest request
    ) {
        Long adminId = 1L; // Replace with JWT user ID
        return ResponseEntity.ok(quizService.createQuiz(request, adminId));
    }

    // USER: Get all active quizzes
    @GetMapping("/quizzes")
    public ResponseEntity<List<QuizResponse>> getAllQuizzes() {
        return ResponseEntity.ok(quizService.getActiveQuizzes());
    }

    // USER: Get quiz by ID
    @GetMapping("/quizzes/{id}")
    public ResponseEntity<QuizResponse> getQuizById(@PathVariable Long id) {
        return ResponseEntity.ok(quizService.getQuizById(id));
    }

    // ADMIN: Deactivate quiz
    @DeleteMapping("/admin/quizzes/{id}")
    public ResponseEntity<Void> deactivateQuiz(@PathVariable Long id) {
        Long adminId = 1L; // Replace with JWT user ID
        quizService.deactivateQuiz(id, adminId);
        return ResponseEntity.noContent().build();
    }
}
