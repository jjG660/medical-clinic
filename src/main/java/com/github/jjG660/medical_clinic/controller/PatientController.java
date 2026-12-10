package com.github.jjG660.medical_clinic.controller;

import com.github.jjG660.medical_clinic.dto.PasswordChangeCommand;
import com.github.jjG660.medical_clinic.dto.PatientCreateCommand;
import com.github.jjG660.medical_clinic.dto.PatientDto;
import com.github.jjG660.medical_clinic.dto.PatientUpdateCommand;
import com.github.jjG660.medical_clinic.service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@Tag(
        name = "Patients",
        description = "Patients management: browse, add, update, remove patients"
)
@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController {
    private final PatientService patientService;

    @Operation(summary = "List all patients")
    @GetMapping
    public List<PatientDto> findAll() {
        return patientService.findAll();
    }

    @Operation(summary = "Find one patient by email")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Patient found"),
            @ApiResponse(responseCode = "404", description = "No patient with this email",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    })
    @GetMapping("/{email}")
    public ResponseEntity<PatientDto> findByEmail(@PathVariable String email) {
        return ResponseEntity.ok(patientService.findByEmail(email));
    }

    @Operation(summary = "Add patient; the location header points to it")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Patient added"),
            @ApiResponse(responseCode = "400", description = "Invalid fields or body in not JSON",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(responseCode = "409", description = "A patient with this email already exists",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    })
    @PostMapping
    public ResponseEntity<PatientDto> add(@Valid @RequestBody PatientCreateCommand command) {
        PatientDto saved = patientService.add(command);
        return ResponseEntity.created(URI.create("/patients/" + saved.email())).body(saved);
    }

    @Operation(summary = "Update patient data")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Patient changed"),
            @ApiResponse(responseCode = "400", description = "Invalid fields or body in not JSON",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(responseCode = "404", description = "No patient with this email",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    })
    @PutMapping("/{email}")
    public ResponseEntity<PatientDto> update(@PathVariable String email, @Valid @RequestBody PatientUpdateCommand command) {
        return ResponseEntity.ok(patientService.update(email, command));
    }

    @Operation(summary = "Change patient password")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Password changed"),
            @ApiResponse(responseCode = "400", description = "Invalid fields or body in not JSON",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(responseCode = "404", description = "No patient with this email",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    })
    @PatchMapping("/{email}/password")
    public ResponseEntity<PatientDto> changePassword(@PathVariable String email, @Valid @RequestBody PasswordChangeCommand command) {
        return ResponseEntity.ok(patientService.changePassword(email, command));
    }

    @Operation(summary = "Remove a patient")
    @ApiResponse(responseCode = "204", description = "Patient removed or never existed")
    @DeleteMapping("/{email}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String email) {
        patientService.delete(email);
    }

}
