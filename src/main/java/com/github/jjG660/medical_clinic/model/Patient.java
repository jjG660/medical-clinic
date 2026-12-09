package com.github.jjG660.medical_clinic.model;

import com.github.jjG660.medical_clinic.exception.MedicalClinicError;
import com.github.jjG660.medical_clinic.exception.MedicalClinicException;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@Getter
@ToString
public class Patient {

    @Setter
    private Long id;

    private String email;

    @ToString.Exclude
    private String password;

    @ToString.Exclude
    private String idCardNo;

    @Setter
    private String firstName;

    @Setter
    private String lastName;

    @Setter
    private String phoneNumber;

    @Setter
    private LocalDate birthday;

    @Builder
    public Patient(String email, String password, String idCardNo, String firstName, String lastName, String phoneNumber, LocalDate birthday) {
        changePassword(password);
        this.email = email;
        this.idCardNo = idCardNo;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        this.birthday = birthday;
    }

    public void changePassword(String password) {
        if (password == null || password.isBlank()) {
            throw new MedicalClinicException(MedicalClinicError.INVALID_PASSWORD, "Password must not be blank");
        }
        this.password = password;
    }
}
