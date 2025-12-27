package com.test.quiz.service;

import com.test.quiz.dto.*;
import com.test.quiz.entity.*;
import com.test.quiz.repository.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class QuestionService {

    private final QuestionRepository questionRepository;
    private final QuizRepository quizRepository;

    public QuestionService(QuestionRepository questionRepository,
                           QuizRepository quizRepository) {
        this.questionRepository = questionRepository;
        this.quizRepository = quizRepository;
    }

    // ADMIN: Create question
    public void createQuestion(QuestionRequest request, Long adminId) {

        Quiz quiz = quizRepository.findById(request.quizId)
                .orElseThrow(() -> new RuntimeException("Quiz not found"));

        Question question = new Question();
        question.setQuiz(quiz);
        question.setType(Question.QuestionType.valueOf(request.type));
        question.setQuestionText(request.questionText);
        question.setCorrectAnswer(request.correctAnswer);
        question.setScore(request.score);
        question.setLastUpdatedBy(adminId);
        question.setLastUpdatedAt(LocalDateTime.now());

        if (request.options != null) {
            List<Option> options = request.options.stream().map(o -> {
                Option option = new Option();
                option.setOptionText(o.optionText);
                option.setQuestion(question);
                return option;
            }).toList();
            question.setOptions(options);
        }

        questionRepository.save(question);
    }

    // USER: Get questions by quiz
    public List<QuestionResponse> getQuestionsByQuiz(Long quizId) {

        return questionRepository.findByQuizIdAndStatus(quizId, "ACTIVE")
                .stream()
                .map(q -> new QuestionResponse(
                        q.getId(),
                        q.getType().name(),
                        q.getQuestionText(),
                        q.getScore(),
                        q.getOptions() == null ? List.of() :
                                q.getOptions().stream()
                                        .map(Option::getOptionText)
                                        .toList()
                ))
                .toList();
    }

    // ADMIN: Delete question (soft delete)
    public void deleteQuestion(Long id, Long adminId) {

        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Question not found"));

        question.setStatus("INACTIVE");
        question.setLastUpdatedBy(adminId);
        question.setLastUpdatedAt(LocalDateTime.now());

        questionRepository.save(question);
    }
}
