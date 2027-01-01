package com.example.examevaluationms.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "quizzes")
public class Quiz extends BaseAssessment {
}
