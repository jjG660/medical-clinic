package com.github.jjG660.medical_clinic.service;

import com.github.jjG660.medical_clinic.dto.PasswordChangeCommand;
import com.github.jjG660.medical_clinic.dto.PatientCreateCommand;
import com.github.jjG660.medical_clinic.dto.PatientDto;
import com.github.jjG660.medical_clinic.dto.PatientUpdateCommand;
import com.github.jjG660.medical_clinic.exception.MedicalClinicError;
import com.github.jjG660.medical_clinic.exception.MedicalClinicException;
import com.github.jjG660.medical_clinic.mapper.PatientMapper;
import com.github.jjG660.medical_clinic.model.Patient;
import com.github.jjG660.medical_clinic.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;

    public List<PatientDto> findAll() {
        return patientMapper.toDto(patientRepository.findAll());
    }

    public PatientDto findByEmail(String email) {
        return patientMapper.toDto(findPatient(email));
    }

    public PatientDto add(PatientCreateCommand command) {
        if (patientRepository.findByEmail(command.email()).isPresent()) {
            throw new MedicalClinicException(MedicalClinicError.PATIENT_ALREADY_EXISTS, "Patient with email: " + command.email() + " already exists");
        }
        Patient patient = Patient.builder()
                .email(command.email())
                .password(command.password())
                .idCardNo(command.idCardNo())
                .firstName(command.firstName())
                .lastName(command.lastName())
                .phoneNumber(command.phoneNumber())
                .birthday(command.birthday())
                .build();

        return patientMapper.toDto(patientRepository.save(patient));
    }

    public PatientDto update(String email, PatientUpdateCommand command) {
        Patient existing = findPatient(email);

        existing.setFirstName(command.firstName());
        existing.setLastName(command.lastName());
        existing.setPhoneNumber(command.phoneNumber());
        existing.setBirthday(command.birthday());
        return patientMapper.toDto(patientRepository.save(existing));
    }

    public PatientDto changePassword(String email, PasswordChangeCommand command) {
        Patient existing = findPatient(email);
        existing.changePassword(command.password());
        return patientMapper.toDto(patientRepository.save(existing));
    }

    private Patient findPatient(String email) {
        return patientRepository.findByEmail(email)
                .orElseThrow(() -> new MedicalClinicException(MedicalClinicError.PATIENT_NOT_FOUND, "patient with email " + email + " not found"));
    }

    public void delete(String email) {
        patientRepository.findByEmail(email)
                .ifPresent(patient -> patientRepository.deleteById(patient.getId()));
    }

}
