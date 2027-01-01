package com.example.examevaluationms.repository;

import com.example.examevaluationms.entity.AssessmentStatus;
import com.example.examevaluationms.entity.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuizRepository extends JpaRepository<Quiz, Long> {

    List<Quiz> findByStatus(AssessmentStatus status);

    List<Quiz> findByNameContainingIgnoreCase(String name);
}
