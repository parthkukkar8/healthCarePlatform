package com.kukkar.patient_service.dto;

import lombok.Data;

@Data
public class PatientResponseDTO {

    //dto is just a java class

    private String id;
    private String name;
    private String address;
    private String email;
    private String dateOfBirth;

    
}
