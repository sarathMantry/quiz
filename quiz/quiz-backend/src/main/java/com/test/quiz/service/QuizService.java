package com.test.quiz.service;

import com.test.quiz.dto.QuizRequest;
import com.test.quiz.dto.QuizResponse;
import com.test.quiz.entity.Quiz;
import com.test.quiz.repository.QuizRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class QuizService {

    private final QuizRepository quizRepository;

    public QuizService(QuizRepository quizRepository) {
        this.quizRepository = quizRepository;
    }

    // ADMIN: Create quiz
    public QuizResponse createQuiz(QuizRequest request, Long adminId) {
        Quiz quiz = new Quiz();
        quiz.setTitle(request.getTitle());
        quiz.setDescription(request.getDescription());
        quiz.setCreatedBy(adminId);
        quiz.setLastUpdatedBy(adminId);
        quiz.setLastUpdatedAt(LocalDateTime.now());

        Quiz savedQuiz = quizRepository.save(quiz);
        return mapToResponse(savedQuiz);
    }

    // USER: Get all active quizzes
    public List<QuizResponse> getActiveQuizzes() {
        return quizRepository.findByStatus(Quiz.Status.ACTIVE)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // USER: Get quiz by ID
    public QuizResponse getQuizById(Long id) {
        Quiz quiz = quizRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quiz not found"));

        return mapToResponse(quiz);
    }

    // ADMIN: Deactivate quiz
    public void deactivateQuiz(Long id, Long adminId) {
        Quiz quiz = quizRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quiz not found"));

        quiz.setStatus(Quiz.Status.INACTIVE);
        quiz.setLastUpdatedBy(adminId);
        quiz.setLastUpdatedAt(LocalDateTime.now());

        quizRepository.save(quiz);
    }

    private QuizResponse mapToResponse(Quiz quiz) {
        return new QuizResponse(
                quiz.getId(),
                quiz.getTitle(),
                quiz.getDescription(),
                quiz.getStatus().name()
        );
    }
}
