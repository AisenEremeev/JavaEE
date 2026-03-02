package com.example.eremeev_aisen.service;

import com.example.eremeev_aisen.dto.CreateStudentRequest;
import com.example.eremeev_aisen.entity.Student;
import com.example.eremeev_aisen.entity.StudentProfile;
import com.example.eremeev_aisen.entity.StudyGroup;
import com.example.eremeev_aisen.exception.ConflictException;
import com.example.eremeev_aisen.exception.NotFoundException;
import com.example.eremeev_aisen.repo.GroupRepository;
import com.example.eremeev_aisen.repo.StudentProfileRepository;
import com.example.eremeev_aisen.repo.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final GroupRepository groupRepository;
    private final StudentProfileRepository profileRepository;

    public Student create(CreateStudentRequest req) {

        if (studentRepository.existsByEmail(req.getEmail())) {
            throw new ConflictException("Email '" + req.getEmail() + "' already exists");
        }
        if (profileRepository.existsByIin(req.getProfile().getIin())) {
            throw new ConflictException("IIN '" + req.getProfile().getIin() + "' already exists");
        }

        StudyGroup group = groupRepository.findById(req.getGroupId())
                .orElseThrow(() -> new NotFoundException("Group with id=" + req.getGroupId() + " not found"));

        StudentProfile profile = StudentProfile.builder()
                .iin(req.getProfile().getIin())
                .phone(req.getProfile().getPhone())
                .address(req.getProfile().getAddress())
                .build();

        Student student = Student.builder()
                .firstName(req.getFirstName())
                .lastName(req.getLastName())
                .email(req.getEmail())
                .age(req.getAge())
                .group(group)
                .profile(profile)
                .build();

        return studentRepository.save(student);
    }

    public Student update(Long id, CreateStudentRequest req) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Student not found"));

        if (!student.getEmail().equals(req.getEmail())
                && studentRepository.existsByEmail(req.getEmail())) {
            throw new ConflictException("Email already exists");
        }

        StudyGroup group = groupRepository.findById(req.getGroupId())
                .orElseThrow(() -> new NotFoundException("Group not found"));

        student.setFirstName(req.getFirstName());
        student.setLastName(req.getLastName());
        student.setEmail(req.getEmail());
        student.setAge(req.getAge());
        student.setGroup(group);

        student.getProfile().setIin(req.getProfile().getIin());
        student.getProfile().setPhone(req.getProfile().getPhone());
        student.getProfile().setAddress(req.getProfile().getAddress());

        return studentRepository.save(student);
    }

    public void delete(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new NotFoundException("Student not found");
        }
        studentRepository.deleteById(id);
    }
}