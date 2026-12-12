package com.github.jjG660.medical_clinic.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record PatientUpdateCommand(
        @NotBlank(message = "first name is required")
        @Size(min = 2, max = 50, message = "first name must be between 2 and 50 characters")
        @Pattern(regexp = "^[\\p{L} '-]+$", message = "first name contains invalid characters")
        String firstName,
        @NotBlank(message = "last name is required")
        @Size(min = 2, max = 50, message = "last name must be between 2 and 50 characters")
        @Pattern(regexp = "^[\\p{L} '-]+$", message = "last name contains invalid characters")
        String lastName,
        @NotBlank(message = "phone number is required")
        @Pattern(regexp = "^\\+?[1-9]\\d{7,14}$", message = "invalid phone number format")
        String phoneNumber,
        @NotNull(message = "birthday is required")
        @Past(message = "birthday must be in the past")
        LocalDate birthday) {
}
