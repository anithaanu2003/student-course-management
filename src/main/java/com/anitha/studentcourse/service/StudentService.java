package com.anitha.studentcourse.service;

import com.anitha.studentcourse.model.Student;
import com.anitha.studentcourse.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    // Queue for waitlisted students
    private final Queue<Student> waitListQueue = new LinkedList<>();

    // Set to avoid duplicate emails
    private final Set<String> studentEmails = new HashSet<>();

    // Map for fast lookup (id → student)
    private final Map<Long, Student> studentCache = new HashMap<>();

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // CREATE
    public Student addStudent(Student student) {

        if (studentEmails.contains(student.getEmail())) {
            throw new RuntimeException("Duplicate email not allowed");
        }

        studentEmails.add(student.getEmail());
        studentCache.put(student.getId(), student);

        return studentRepository.save(student);
    }

    // READ ALL
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // READ BY ID
    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    // DELETE
    public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id).orElse(null);
        if (student != null) {
            studentEmails.remove(student.getEmail());
            studentCache.remove(id);
            studentRepository.deleteById(id);
        }
    }
}
