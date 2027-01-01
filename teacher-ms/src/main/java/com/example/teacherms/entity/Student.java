package com.example.teacherms.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int age;
    private String rollNo;
    private String designation; // class1, class2, .... class12
    private String grade;       // A, B, ..., F

    public Student() {
    }

    public Student(String name, int age, String rollNo, String designation, String grade) {
        this.name = name;
        this.age = age;
        this.rollNo = rollNo;
        this.designation = designation;
        this.grade = grade;
    }
}
