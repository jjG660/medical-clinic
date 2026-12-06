package com.github.jjG660.medical_clinic.controller;

import com.github.jjG660.medical_clinic.dto.PasswordChangeCommand;
import com.github.jjG660.medical_clinic.dto.PatientCreateCommand;
import com.github.jjG660.medical_clinic.dto.PatientDto;
import com.github.jjG660.medical_clinic.dto.PatientUpdateCommand;
import com.github.jjG660.medical_clinic.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController {
    private final PatientService patientService;

    @GetMapping
    public List<PatientDto> findAll() {
        return patientService.findAll();
    }

    @GetMapping("/{email}")
    public ResponseEntity<PatientDto> findByEmail(@PathVariable String email) {
        return patientService.findByEmail(email)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<PatientDto> add(@Valid @RequestBody PatientCreateCommand command) {
        PatientDto saved = patientService.add(command);
        return ResponseEntity.created(URI.create("/patients/" + saved.email())).body(saved);
    }

    @PutMapping("/{email}")
    public ResponseEntity<PatientDto> update(@PathVariable String email, @Valid @RequestBody PatientUpdateCommand command) {
        return patientService.update(email, command)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{email}/password")
    public ResponseEntity<PatientDto> changePassword(@PathVariable String email, @Valid @RequestBody PasswordChangeCommand command) {
        return patientService.changePassword(email, command)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{email}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String email) {
        patientService.delete(email);
    }

}
