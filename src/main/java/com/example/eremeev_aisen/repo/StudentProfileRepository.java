package com.example.eremeev_aisen.repo;

import com.example.eremeev_aisen.entity.StudentProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentProfileRepository extends JpaRepository<StudentProfile, Long> {
    boolean existsByIin(String iin);
}