package com.kukkar.patient_service.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kukkar.patient_service.Model.Patient;

@Repository
public interface  PatientRepository extends  JpaRepository<Patient, UUID>{

    public boolean existsByEmail(String email);
    
}
