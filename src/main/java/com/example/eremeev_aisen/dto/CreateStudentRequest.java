package com.example.eremeev_aisen.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CreateStudentRequest {

    @NotBlank(message = "First name is required")
    @Size(min = 2, max = 30)
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(min = 2, max = 30)
    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Email format is invalid")
    private String email;

    @NotNull(message = "Age is required")
    @Min(value = 16, message = "Age must be >= 16")
    @Max(value = 80, message = "Age must be <= 80")
    private Integer age;

    @NotNull(message = "groupId is required")
    private Long groupId;

    @Valid
    @NotNull(message = "Profile is required")
    private StudentProfileDto profile;
}