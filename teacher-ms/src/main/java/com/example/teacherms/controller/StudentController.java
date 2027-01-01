package com.example.teacherms.controller;

import com.example.teacherms.entity.Student;
import com.example.teacherms.service.TeacherService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final TeacherService teacherService;

    public StudentController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @PostMapping
    public ResponseEntity<Student> saveStudent(@RequestBody Student student) {
        Student saved = teacherService.saveStudent(student);
        return ResponseEntity.ok(saved);
    }

    @GetMapping
    public ResponseEntity<List<Student>> showAllStudents() {
        return ResponseEntity.ok(teacherService.findAllStudents());
    }
}
