package com.example.eremeev_aisen.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.eremeev_aisen.entity.StudyGroup;

public interface GroupRepository extends JpaRepository<StudyGroup, Long> {
    boolean existsByName(String name);
}