package com.example.eremeev_aisen.controller;

import com.example.eremeev_aisen.dto.CreateStudentRequest;
import com.example.eremeev_aisen.entity.Student;
import com.example.eremeev_aisen.repo.StudentRepository;
import com.example.eremeev_aisen.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentRepository studentRepository;
    private final StudentService studentService;

    @PostMapping
    public Student create(@Valid @RequestBody CreateStudentRequest req) {
        return studentService.create(req);
    }

    @GetMapping
    public List<Student> list() {
        return studentRepository.findAll();
    }

    @PutMapping("/{id}")
    public Student update(@PathVariable Long id,
                          @Valid @RequestBody CreateStudentRequest req) {
        return studentService.update(id, req);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        studentService.delete(id);
    }
}