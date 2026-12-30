package com.example.teacherms.entity;

import com.example.teacherms.enums.Subjects;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Teacher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String teacherId;
    private String name;
    private int age;

    @ElementCollection
    private List<Subjects> specializedSubjects;

    public Teacher() {
    }

    public Teacher(String teacherId, String name, int age, List<Subjects> specializedSubjects) {
        this.teacherId = teacherId;
        this.name = name;
        this.age = age;
        this.specializedSubjects = specializedSubjects;
    }
}