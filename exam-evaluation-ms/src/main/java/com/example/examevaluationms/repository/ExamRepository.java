package com.example.examevaluationms.repository;

import com.example.examevaluationms.entity.AssessmentStatus;
import com.example.examevaluationms.entity.Exam;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExamRepository extends JpaRepository<Exam, Long> {

    List<Exam> findByStatus(AssessmentStatus status);

    List<Exam> findByTeacherAssignedId(Long teacherId);

    List<Exam> findByTeacherToEvaluateId(Long teacherId);

    List<Exam> findByClassForTheExamAndSubjectOfExam(String classForTheExam, String subjectOfExam);

    List<Exam> findByYearOfOccurring(int year);

    List<Exam> findByStudentsStudentId(Long studentId);
}
