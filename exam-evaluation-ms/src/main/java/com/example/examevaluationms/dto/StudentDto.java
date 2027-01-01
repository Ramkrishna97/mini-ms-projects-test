package com.example.examevaluationms.dto;

import com.example.examevaluationms.entity.EnrolledStudent;

public record StudentDto(Long studentId, String name, String rollNumber) {

    public static StudentDto from(EnrolledStudent s) {
        return new StudentDto(s.getStudentId(), s.getName(), s.getRollNumber());
    }

    public EnrolledStudent toEntity() {
        return new EnrolledStudent(studentId, name, rollNumber);
    }
}
