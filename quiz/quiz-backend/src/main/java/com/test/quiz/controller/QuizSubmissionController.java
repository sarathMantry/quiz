package com.test.quiz.controller;

import com.test.quiz.dto.*;
import com.test.quiz.security.SecurityUtil;
import com.test.quiz.service.QuizSubmissionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class QuizSubmissionController {

    private final QuizSubmissionService submissionService;

    public QuizSubmissionController(QuizSubmissionService submissionService) {
        this.submissionService = submissionService;
    }

    // USER: Submit quiz
    @PostMapping("/quizzes/submit")
    public ResponseEntity<QuizResultResponse> submitQuiz(
            @RequestBody QuizSubmissionRequest request) {

        Long userId = 2L; // Extract from JWT later
        return ResponseEntity.ok(
                submissionService.submitQuiz(request, userId)
        );
    }

    @GetMapping("/admin/quizzes/{id}/results")
    public ResponseEntity<List<QuizAdminResultResponse>> getQuizResults(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                submissionService.getResultsByQuiz(id)

        );
    }


    @GetMapping("/users/me/results")
    public ResponseEntity<List<UserResultResponse>> myResults() {

        Long userId = SecurityUtil.getCurrentUserId();
        return ResponseEntity.ok(
                submissionService.getUserResults(userId)
        );
    }

}
