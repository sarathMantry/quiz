package com.test.quiz.repository;

import com.test.quiz.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {

    List<Question> findByQuizIdAndStatus(Long quizId, String status);
}
