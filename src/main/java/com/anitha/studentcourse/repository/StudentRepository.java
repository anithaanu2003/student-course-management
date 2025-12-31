package com.anitha.studentcourse.repository;

import com.anitha.studentcourse.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
