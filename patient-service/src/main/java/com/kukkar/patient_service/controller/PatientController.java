package com.kukkar.patient_service.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kukkar.patient_service.dto.PatientRequestDTO;
import com.kukkar.patient_service.dto.PatientResponseDTO;
import com.kukkar.patient_service.dto.validators.CreatePatientValidationGroup;
import com.kukkar.patient_service.service.PatientService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.groups.Default;



@RestController
@RequestMapping("/patients")
@Tag(name="Patient",description="API for managing patients")
public class PatientController {

    //controller will interact with service layer
    private PatientService patientSerive;

    //constructor injection
    public PatientController(PatientService patientService){
        this.patientSerive=patientService;

    }

    
 
    @GetMapping("/getAllPatients")
    @Operation(summary="Get all Patients")
    public ResponseEntity<List<PatientResponseDTO>> getPatients(){

        List<PatientResponseDTO> allPatients = patientSerive.getPatients();
        return ResponseEntity.ok().body(allPatients);



    }

    @PostMapping("/addPatient")
    @Operation(summary="Update a patient")
    public ResponseEntity<PatientResponseDTO> addPatient( @Validated({Default.class,CreatePatientValidationGroup.class}) @RequestBody PatientRequestDTO patientRequestDTO){
        //a request came from user , we mapped it to patientRequestDTO
        PatientResponseDTO patientResponseDto = patientSerive.addPatient(patientRequestDTO);
        return ResponseEntity.ok().body(patientResponseDto);


    }

    @PutMapping("/updatePatient/{id}")
    @Operation(summary="Update a patient")
    public ResponseEntity<PatientResponseDTO> updatePatient(@PathVariable UUID id , @Validated({Default.class}) @RequestBody PatientRequestDTO patientRequestDTO){

        //based on id it will update patient 

        PatientResponseDTO res= patientSerive.updatePatient(id, patientRequestDTO);
        return ResponseEntity.ok().body(res);

    }


    @DeleteMapping("/delete/{id}")
    @Operation(summary="Delete a patient")
    public ResponseEntity<Void> delete(@PathVariable UUID id){

        patientSerive.deletePatientById(id);
        return ResponseEntity.noContent().build();

    }
    
    


    
}
