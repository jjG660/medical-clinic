package com.github.jjG660.medical_clinic.repository;

import com.github.jjG660.medical_clinic.model.Patient;
import org.springframework.stereotype.Repository;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryPatientRepository implements PatientRepository {
    private final Map<Long, Patient> patients = new LinkedHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    @Override
    public List<Patient> findAll() {
        return java.util.List.copyOf(patients.values());
    }

    @Override
    public Optional<Patient> findByEmail(String email) {
        return patients.values().stream()
                .filter(patient -> patient.getEmail().equals(email))
                .findFirst();
    }

    @Override
    public Patient save(Patient patient) {
        if (patient.getId() == null) {
            patient.setId(nextId.getAndIncrement());
        }
        patients.put(patient.getId(), patient);
        return patient;
    }

    @Override
    public void deleteById(Long id) {
        patients.remove(id);
    }
}
