package com.github.jjG660.medical_clinic.repository;

import com.github.jjG660.medical_clinic.model.Patient;

import java.util.List;
import java.util.Optional;

public interface PatientRepository {

    List<Patient> findAll();

    Optional<Patient> findByEmail(String email);

    Patient save(Patient patient);

    void deleteById(Long id);
}
