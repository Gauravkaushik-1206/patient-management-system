package com.example.patientservice.repository;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.patientservice.model.Patient;

import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepository extends JpaRepository<Patient, UUID> {
    boolean existsByEmail(String email);
    boolean existsByEmailAndIdNot(String email,UUID id);

}
