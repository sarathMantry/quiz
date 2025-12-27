package com.test.quiz.service;

import com.test.quiz.dto.*;
import com.test.quiz.entity.*;
import com.test.quiz.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class QuizSubmissionService {

    private final QuizRepository quizRepository;
    private final QuestionRepository questionRepository;
    private final QuizAttemptRepository attemptRepository;
    private final AnswerRepository answerRepository;

    public QuizSubmissionService(
            QuizRepository quizRepository,
            QuestionRepository questionRepository,
            QuizAttemptRepository attemptRepository,
            AnswerRepository answerRepository) {

        this.quizRepository = quizRepository;
        this.questionRepository = questionRepository;
        this.attemptRepository = attemptRepository;
        this.answerRepository = answerRepository;
    }


    @Transactional
    public QuizResultResponse submitQuiz(QuizSubmissionRequest request, Long userId) {

        Quiz quiz = quizRepository.findById(request.quizId)
                .orElseThrow(() -> new RuntimeException("Quiz not found"));

        List<Question> questions =
                questionRepository.findByQuizIdAndStatus(quiz.getId(), "ACTIVE");

        int totalScore = questions.stream()
                .mapToInt(Question::getScore)
                .sum();

        QuizAttempt attempt = new QuizAttempt();
        attempt.setQuiz(quiz);
        attempt.setUserId(userId);
        attempt.setTotalScore(totalScore);

        attempt = attemptRepository.save(attempt);

        int obtainedScore = 0;
        List<Answer> answerEntities = new ArrayList<>();

        for (AnswerRequest ar : request.answers) {

            Question question = questions.stream()
                    .filter(q -> q.getId().equals(ar.questionId))
                    .findFirst()
                    .orElseThrow(() -> new RuntimeException("Invalid question"));

            boolean isCorrect = question.getCorrectAnswer()
                    .equalsIgnoreCase(ar.answer);

            int scoreAwarded = isCorrect ? question.getScore() : 0;
            obtainedScore += scoreAwarded;

            Answer answer = new Answer();
            answer.setAttempt(attempt);
            answer.setQuestion(question);
            answer.setUserAnswer(ar.answer);
            answer.setCorrect(isCorrect);
            answer.setScoreAwarded(scoreAwarded);

            answerEntities.add(answer);
        }

        answerRepository.saveAll(answerEntities);

        attempt.setObtainedScore(obtainedScore);
        attemptRepository.save(attempt);

        return new QuizResultResponse(
                attempt.getId(),
                totalScore,
                obtainedScore
        );
    }

    public List<QuizAdminResultResponse> getResultsByQuiz(Long quizId) {

        return attemptRepository.findByQuizId(quizId)
                .stream()
                .map(a -> new QuizAdminResultResponse(
                        a.getId(),
                        a.getUserId(),
                        a.getTotalScore(),
                        a.getObtainedScore()
                ))
                .toList();
    }

    public List<UserResultResponse> getUserResults(Long userId) {

        return attemptRepository.findByUserId(userId)
                .stream()
                .map(a -> new UserResultResponse(
                        a.getQuiz().getId(),
                        a.getTotalScore(),
                        a.getObtainedScore(),
                        a.getAttemptedAt()
                ))
                .toList();
    }


}
