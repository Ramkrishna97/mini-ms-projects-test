package com.example.examevaluationms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

/** One question. Its index is its position in the list. */
@Embeddable
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public class Question {

    @Column(nullable = false, length = 4000)
    private String questionDetail;

    @Column(nullable = false, length = 2000)
    private String correctAnswer;

    @Column(nullable = false)
    private int marks;

    @Column(length = 4000)
    private String solutionDetails;
}
