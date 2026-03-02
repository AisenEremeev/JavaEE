package com.example.eremeev_aisen.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class StudentProfileDto {

    @NotBlank(message = "IIN is required")
    @Pattern(regexp = "\\d{12}", message = "IIN must be exactly 12 digits")
    private String iin;

    @NotBlank(message = "Phone is required")
    @Pattern(regexp = "^[+]?\\d{10,15}$", message = "Phone must contain 10..15 digits, optional +")
    private String phone;

    private String address;
}