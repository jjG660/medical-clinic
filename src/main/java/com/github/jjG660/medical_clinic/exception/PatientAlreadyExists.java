package com.github.jjG660.medical_clinic.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class PatientAlreadyExists extends RuntimeException {
    public PatientAlreadyExists(String email) {
        super("Patient with email: " + email + " already exists");
    }
}
