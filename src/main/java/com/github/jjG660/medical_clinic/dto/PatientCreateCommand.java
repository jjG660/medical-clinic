package com.github.jjG660.medical_clinic.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record PatientCreateCommand(
        @NotBlank(message = "email is required")
        String email,
        @NotBlank(message = "password is required")
        String password,
        @NotBlank(message = "id card number is required")
        String idCardNo,
        @NotBlank(message = "first name is required")
        String firstName,
        @NotBlank(message = "last name is required")
        String lastName,
        @NotBlank(message = "phone number is required")
        String phoneNumber,
        @NotNull(message = "birthday is required")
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
