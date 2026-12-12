package com.github.jjG660.medical_clinic.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record PatientCreateCommand(
        @NotBlank(message = "email is required")
        @Email(message = "invalid email format")
        @Size(max = 255, message = "email cannot exceed 255 characters")
        String email,
        @NotBlank(message = "password is required")
        @Size(min = 8, max = 72, message = "password must be between 8 and 72 characters")
        @Pattern(
                regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!]).*$",
                message = "password must contain at least one digit, lower, upper case and special character"
        )
        String password,
        @NotBlank(message = "id card number is required")
        @Pattern(regexp = "^[A-Z]{3}\\d{6}$", message = "invalid id card format")
        String idCardNo,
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

    @Override
    public String toString() {
        return "PatientCreateCommand[" +
                "email=" + email + ", " +
                "firstName=" + firstName + ", " +
                "lastName=" + lastName + ", " +
                "phoneNumber=" + phoneNumber + ", " +
                "birthday=" + birthday +
                "]";
    }
}
