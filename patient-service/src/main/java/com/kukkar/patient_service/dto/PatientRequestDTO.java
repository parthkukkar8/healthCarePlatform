package com.kukkar.patient_service.dto;

import com.kukkar.patient_service.dto.validators.CreatePatientValidationGroup;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class PatientRequestDTO {

    //request given by user will be mapped to this java object 

    @NotBlank(message="name cannt be blan")
    @Size(max=10,message="name cannot exceed 10 characters")
    private String name;

    @Email
    @NotBlank
    private String email;

    @NotBlank
    private String address;

    @NotBlank
    private String dateOfBirth;

    @NotBlank(groups=CreatePatientValidationGroup.class,message="sir pls enter registered date")
    private String registeredDate;
    
    
}
