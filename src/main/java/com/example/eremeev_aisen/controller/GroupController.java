package com.example.eremeev_aisen.controller;

import com.example.eremeev_aisen.dto.CreateGroupRequest;
import com.example.eremeev_aisen.entity.StudyGroup;
import com.example.eremeev_aisen.repo.GroupRepository;
import com.example.eremeev_aisen.service.GroupService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/groups")
@RequiredArgsConstructor
public class GroupController {

    private final GroupRepository groupRepository;
    private final GroupService groupService;

    @PostMapping
    public StudyGroup create(@Valid @RequestBody CreateGroupRequest req) {
        return groupService.create(req.getName());
    }

    @GetMapping
    public List<StudyGroup> list() {
        return groupRepository.findAll();
    }
}