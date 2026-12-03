package com.github.jjG660.medical_clinic.service;

import com.github.jjG660.medical_clinic.dto.PasswordChangeCommand;
import com.github.jjG660.medical_clinic.dto.PatientCreateCommand;
import com.github.jjG660.medical_clinic.dto.PatientDto;
import com.github.jjG660.medical_clinic.dto.PatientUpdateCommand;
import com.github.jjG660.medical_clinic.exception.PatientAlreadyExists;
import com.github.jjG660.medical_clinic.model.Patient;
import com.github.jjG660.medical_clinic.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;

    public List<PatientDto> findAll() {
        return patientRepository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    public Optional<PatientDto> findByEmail(String email) {
        return patientRepository.findByEmail(email).map(this::toDto);
    }

    public PatientDto add(PatientCreateCommand command) {
        if (patientRepository.findByEmail(command.email()).isPresent()) {
            throw new PatientAlreadyExists(command.email());
        }
        Patient patient = new Patient(command.email(), command.password(),
                command.idCardNo(), command.firstName(), command.lastName(),
                command.phoneNumber(), command.birthday());
        return toDto(patientRepository.save(patient));
    }

    public Optional<PatientDto> update(String email, PatientUpdateCommand command) {
        return patientRepository.findByEmail(email).map(existing -> {
            existing.setIdCardNo(command.idCardNo());
            existing.setFirstName(command.firstName());
            existing.setLastName(command.lastName());
            existing.setPhoneNumber(command.phoneNumber());
            existing.setBirthday(command.birthday());
            return toDto(patientRepository.save(existing));
        });
    }

    public Optional<PatientDto> changePassword(String email, PasswordChangeCommand command) {
        return patientRepository.findByEmail(email).map(existing -> {
            existing.changePassword(command.password());
            return toDto(patientRepository.save(existing));
        });
    }

    public void delete(String email) {
        patientRepository.findByEmail(email)
                .ifPresent(patient -> patientRepository.deleteById(patient.getId()));
    }

    private PatientDto toDto(Patient patient) {
        return new PatientDto(patient.getId(), patient.getEmail(), patient.getFirstName(),
                patient.getLastName(), patient.getPhoneNumber(), patient.getBirthday());
    }
}
