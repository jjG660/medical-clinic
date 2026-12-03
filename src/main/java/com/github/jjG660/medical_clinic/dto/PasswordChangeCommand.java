package com.github.jjG660.medical_clinic.dto;

public record PasswordChangeCommand(String password) {

    @Override
    public String toString() {
        return "PasswordChangeCommand[password=***]";
    }
}
