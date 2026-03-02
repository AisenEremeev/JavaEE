package com.example.eremeev_aisen.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.eremeev_aisen.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
    boolean existsByEmail(String email);
}