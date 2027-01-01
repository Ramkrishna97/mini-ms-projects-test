package com.example.examevaluationms.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "exams")
@Getter
@Setter
public class Exam extends BaseAssessment {

    private Long teacherAssignedId;

    private Long teacherToEvaluateId;

    private String subjectOfExam;

    private String classForTheExam;

    private int passingMarks;

    private int yearOfOccurring;

    @ElementCollection
    @CollectionTable(name = "exam_students", joinColumns = @JoinColumn(name = "exam_id"))
    private List<EnrolledStudent> students = new ArrayList<>();

    @PrePersist
    @PreUpdate
    private void applyDefaultsAndValidate() {
        if (teacherToEvaluateId == null) {
            teacherToEvaluateId = teacherAssignedId;
        }
        if (passingMarks < 0 || passingMarks > getTotalMarks()) {
            throw new IllegalStateException("passingMarks must be between 0 and totalMarks");
        }
    }
}
