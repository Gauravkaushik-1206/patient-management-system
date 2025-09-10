package com.example.patientservice.controller;

import com.example.patientservice.dto.PatientRequestDTO;
import com.example.patientservice.dto.PatientResponseDTO;
import com.example.patientservice.exception.EmailAlreadyExistsException;
import com.example.patientservice.repository.PatientRepository;
import com.example.patientservice.service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jdk.jfr.Description;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/patients")
@Tag(name="Patient", description = "API for managing Patients")
public class PatientController {
    private final PatientService patientService;
    private final PatientRepository patientRepository;

    public PatientController(PatientService patientService, PatientRepository patientRepository) {
        this.patientService = patientService;
        this.patientRepository = patientRepository;
    }
    @GetMapping
    @Operation(summary = "Get all the patients")
    public ResponseEntity<List<PatientResponseDTO>> getPatients(){
        List<PatientResponseDTO> patients = patientService.getPatients();
        return ResponseEntity.ok().body(patients);
    }

    @PostMapping
    @Operation(summary = "Create a new Patient")
    public ResponseEntity<PatientResponseDTO> createPatient(@Valid @RequestBody PatientRequestDTO patientRequestDTO){
        PatientResponseDTO pateintResponseDTO = patientService.createPatient(patientRequestDTO);
        return ResponseEntity.ok().body(pateintResponseDTO);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update the patient")
    public ResponseEntity<PatientResponseDTO> updatePatient(@PathVariable UUID id,@RequestBody PatientRequestDTO patientRequestDTO){
        PatientResponseDTO pateintResponseDTO = patientService.updatePatient(id,patientRequestDTO);
        return ResponseEntity.ok().body(pateintResponseDTO);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete the patient")
    public ResponseEntity<Void> deletePatient(@PathVariable UUID id){
        patientRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
