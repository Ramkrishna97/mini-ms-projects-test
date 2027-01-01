package com.example.teacherms.service;

import com.example.teacherms.entity.Student;
import com.example.teacherms.entity.Teacher;
import com.example.teacherms.repository.StudentRepository;
import com.example.teacherms.repository.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TeacherService {

    private final TeacherRepository teacherRepository;
    private final StudentRepository studentRepository;

    public TeacherService(TeacherRepository teacherRepository, StudentRepository studentRepository) {
        this.teacherRepository = teacherRepository;
        this.studentRepository = studentRepository;
    }

    public Teacher create(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    public List<Teacher> findAll() {
        return teacherRepository.findAll();
    }

    public Optional<Teacher> findById(Long id) {
        return teacherRepository.findById(id);
    }

    public Teacher updateById(Long id, Teacher teacher) {
        Teacher existing = teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found with id: " + id));
        existing.setTeacherId(teacher.getTeacherId());
        existing.setName(teacher.getName());
        existing.setAge(teacher.getAge());
        existing.setSpecializedSubjects(teacher.getSpecializedSubjects());
        return teacherRepository.save(existing);
    }

    public void deleteAll() {
        teacherRepository.deleteAll();
    }

    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    public List<Student> findAllStudents() {
        return studentRepository.findAll();
    }
}