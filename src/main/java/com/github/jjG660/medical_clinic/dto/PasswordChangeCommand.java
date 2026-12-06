package com.github.jjG660.medical_clinic.dto;

import jakarta.validation.constraints.NotBlank;

public record PasswordChangeCommand(@NotBlank(message = "password is required") String password) {

    @Override
    public String toString() {
        return "PasswordChangeCommand[password=***]";
    }
}
