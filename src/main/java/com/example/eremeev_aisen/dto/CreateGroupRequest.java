package com.example.eremeev_aisen.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateGroupRequest {
    @NotBlank(message = "Group name is required")
    @Size(min = 2, max = 30, message = "Group name length must be 2..30")
    private String name;
}