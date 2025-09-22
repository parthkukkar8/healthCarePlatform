package com.kukkar.patient_service.service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.kukkar.billing_service.BillingResponse;
import com.kukkar.patient_service.Mapper.Mapper;
import com.kukkar.patient_service.Model.Patient;
import com.kukkar.patient_service.dto.PatientRequestDTO;
import com.kukkar.patient_service.dto.PatientResponseDTO;
import com.kukkar.patient_service.exception.EmailAlreadyExistException;
import com.kukkar.patient_service.exception.PatientNotFoundException;
import com.kukkar.patient_service.grpc.BillingServiceGrpcClient;
import com.kukkar.patient_service.kafka.kafkaProducer;
import com.kukkar.patient_service.repository.PatientRepository;

@Service
public class PatientService {

    //in service layer buisness logic is handled
    private static final Logger log = LoggerFactory.getLogger(
      PatientService.class);


    private PatientRepository patientRepository;
    private final BillingServiceGrpcClient billingServiceGrpcClient;
    private final kafkaProducer kafkaProducer;
    


    //constructor injection
    public PatientService(PatientRepository patientRepository,BillingServiceGrpcClient billingServiceGrpcClient,kafkaProducer kafkaProducer) {
        this.patientRepository=patientRepository;
        this.billingServiceGrpcClient=billingServiceGrpcClient;
        this.kafkaProducer=kafkaProducer;
    }

    

   public List<PatientResponseDTO> getPatients(){

    List<Patient>allPatients = patientRepository.findAll();

    return allPatients.stream().map(patient -> Mapper.toDTO(patient)).toList();


    }


    public PatientResponseDTO addPatient(PatientRequestDTO patientRequestDTO){

        if(patientRepository.existsByEmail(patientRequestDTO.getEmail())){
            throw new EmailAlreadyExistException("a patient with this email already exist");
        }
        //map this patientRequestDTO to patient object cause repository expects patient object 
        Patient receivedPatient = Mapper.toModal(patientRequestDTO);
        Patient patient = patientRepository.save(receivedPatient);

        //her create billing account for patient 
        BillingResponse res= billingServiceGrpcClient.createBillingAccount(receivedPatient.getId().toString(), receivedPatient.getName(), receivedPatient.getEmail());
         log.info("response is "+res.toString());

         kafkaProducer.sendEvent(patient);

        return Mapper.toDTO(patient);

    }

    public PatientResponseDTO updatePatient(UUID id , PatientRequestDTO patientRequestDTO){
        
        //whatever the id is passed by user it should exist 
        Patient patient = patientRepository.findById(id).orElseThrow(()->new PatientNotFoundException("patient with this id not found "+id));

        //now it is sure that whatever id user passed there is a patient corresponding to it 
        patient.setAddress(patientRequestDTO.getAddress());
        patient.setDateOfBirth(LocalDate.parse(patientRequestDTO.getDateOfBirth()));
        patient.setName(patientRequestDTO.getName());
        patient.setEmail(patientRequestDTO.getEmail());

        patientRepository.save(patient);

        //return the updated patient 
        return Mapper.toDTO(patient);


    }

    public void deletePatientById(UUID id){
        patientRepository.deleteById(id);
    }
    
}
