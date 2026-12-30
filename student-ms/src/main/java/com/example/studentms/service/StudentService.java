package com.example.studentms.service;

import com.example.studentms.entity.Student;
import com.example.studentms.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student create(Student student) {
        return studentRepository.save(student);
    }

    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    public Optional<Student> findById(Long id) {
        return studentRepository.findById(id);
    }

    public Student update(Long id, Student student) {
        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
        existing.setName(student.getName());
        existing.setAge(student.getAge());
        existing.setRollNo(student.getRollNo());
        existing.setDesignation(student.getDesignation());
        existing.setGrade(student.getGrade());
        return studentRepository.save(existing);
    }

    public void deleteAll() {
        studentRepository.deleteAll();
    }
}
