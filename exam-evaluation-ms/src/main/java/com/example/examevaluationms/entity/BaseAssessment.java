package com.example.examevaluationms.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Fields shared by Quiz and Exam. */
@MappedSuperclass
@Getter
@Setter
public abstract class BaseAssessment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Setter(lombok.AccessLevel.NONE)
    private int totalQuestions;

    @Setter(lombok.AccessLevel.NONE)
    private int totalMarks;

    @ElementCollection
    @OrderColumn(name = "question_index")
    @Setter(lombok.AccessLevel.NONE)
    private List<Question> questions = new ArrayList<>();

    private int totalAttempted;

    private int attemptsCount; // reserved, not used yet

    private Integer timeAllocatedMinutes;

    private Integer timeTakenMinutes;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AssessmentStatus status = AssessmentStatus.PUBLISHED;

    public List<Question> getQuestions() {
        return Collections.unmodifiableList(questions);
    }

    public void setQuestions(List<Question> newQuestions) {
        List<Question> copy = new ArrayList<>(newQuestions);
        questions.clear();
        questions.addAll(copy);
        recalculateTotals();
    }

    public void addQuestion(Question question) {
        questions.add(question);
        recalculateTotals();
    }

    public int getMarks(int questionIndex) {
        return questions.get(questionIndex).getMarks();
    }

    private void recalculateTotals() {
        totalQuestions = questions.size();
        totalMarks = questions.stream().mapToInt(Question::getMarks).sum();
    }
}
