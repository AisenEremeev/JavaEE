package com.example.eremeev_aisen.service;

import com.example.eremeev_aisen.entity.StudyGroup;
import com.example.eremeev_aisen.exception.ConflictException;
import com.example.eremeev_aisen.repo.GroupRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GroupService {

    private final GroupRepository groupRepository;

    public StudyGroup create(String name) {
        if (groupRepository.existsByName(name)) {
            throw new ConflictException("Group with name '" + name + "' already exists");
        }
        StudyGroup g = StudyGroup.builder().name(name).build();
        return groupRepository.save(g);
    }
}