package com.github.jjG660.medical_clinic.dto;

import java.time.LocalDate;

public record PatientUpdateCommand(
        String idCardNo,
        String firstName,
        String lastName,
        String phoneNumber,
        LocalDate birthday) {

    @Override
    public String toString() {
        return "PatientUpdateCommand[" +
                "firstName=" + firstName + ", " +
                "lastName=" + lastName + ", " +
                "phoneNumber=" + phoneNumber + ", " +
                "birthday=" + birthday +
                "]";
    }
}
