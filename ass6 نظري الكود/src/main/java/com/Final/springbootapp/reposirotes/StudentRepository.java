package com.Final.springbootapp.reposirotes;

import com.Final.springbootapp.models.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
