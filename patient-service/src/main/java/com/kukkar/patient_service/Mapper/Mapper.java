package com.kukkar.patient_service.Mapper;

import java.time.LocalDate;

import com.kukkar.patient_service.Model.Patient;
import com.kukkar.patient_service.dto.PatientRequestDTO;
import com.kukkar.patient_service.dto.PatientResponseDTO;

public class Mapper {

    public static PatientResponseDTO toDTO(Patient patient){

        //map it to PatientResponseDTO
        PatientResponseDTO patientResponseDTO = new PatientResponseDTO();
        patientResponseDTO.setAddress(patient.getAddress().toString());
        patientResponseDTO.setEmail(patient.getEmail().toString());
        patientResponseDTO.setName(patient.getName().toString());
        patientResponseDTO.setDateOfBirth(patient.getDateOfBirth().toString());
        patientResponseDTO.setId(patient.getId().toString());

        return patientResponseDTO;




    }

    public static Patient toModal(PatientRequestDTO patientRequestDTO){
        Patient newPatient = new Patient();
        newPatient.setAddress(patientRequestDTO.getAddress());
        newPatient.setDateOfBirth(LocalDate.parse(patientRequestDTO.getDateOfBirth()));
        newPatient.setEmail(patientRequestDTO.getEmail());
        newPatient.setName(patientRequestDTO.getName());
        newPatient.setRegisterDate(LocalDate.parse(patientRequestDTO.getRegisteredDate()));
        return newPatient;

    }
    
}
