package com.github.jjG660.medical_clinic.service;

import com.github.jjG660.medical_clinic.dto.PasswordChangeCommand;
import com.github.jjG660.medical_clinic.dto.PatientCreateCommand;
import com.github.jjG660.medical_clinic.dto.PatientDto;
import com.github.jjG660.medical_clinic.dto.PatientUpdateCommand;
import com.github.jjG660.medical_clinic.exception.PatientAlreadyExists;
import com.github.jjG660.medical_clinic.mapper.PatientMapper;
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
    private final PatientMapper patientMapper;

    public List<PatientDto> findAll() {
        return patientMapper.toDto(patientRepository.findAll());
    }

    public Optional<PatientDto> findByEmail(String email) {
        return patientRepository.findByEmail(email).map(patientMapper::toDto);
    }

    public PatientDto add(PatientCreateCommand command) {
        if (patientRepository.findByEmail(command.email()).isPresent()) {
            throw new PatientAlreadyExists(command.email());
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

    public Optional<PatientDto> update(String email, PatientUpdateCommand command) {
        return patientRepository.findByEmail(email).map(existing -> {
            existing.setIdCardNo(command.idCardNo());
            existing.setFirstName(command.firstName());
            existing.setLastName(command.lastName());
            existing.setPhoneNumber(command.phoneNumber());
            existing.setBirthday(command.birthday());
            return patientMapper.toDto(patientRepository.save(existing));
        });
    }

    public Optional<PatientDto> changePassword(String email, PasswordChangeCommand command) {
        return patientRepository.findByEmail(email).map(existing -> {
            existing.changePassword(command.password());
            return patientMapper.toDto(patientRepository.save(existing));
        });
    }

    public void delete(String email) {
        patientRepository.findByEmail(email)
                .ifPresent(patient -> patientRepository.deleteById(patient.getId()));
    }

}
