package com.kukkar.patient_service.kafka;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.kukkar.patient_service.Model.Patient;

import patient.events.PatientEvent;

//to ensure that this class is being managed by spring
@Service
public class kafkaProducer {
    private static final Logger log = LoggerFactory.getLogger(
      KafkaProducer.class);

    private final KafkaTemplate<String,byte[]>kafkaTemplate;  //indicates the producer will send event of type (of type string) value pair
    public kafkaProducer(KafkaTemplate<String,byte[]>kafkaTemplate){
        this.kafkaTemplate=kafkaTemplate;
    }

    //a method to send event to kafka topic
    public void sendEvent(Patient patient){

        PatientEvent event = PatientEvent.newBuilder()
        .setPatientId(patient.getId().toString())

        .setName(patient.getName())
        .setEmail(patient.getEmail())
        .setEventType("PATIENT_CREATED")
        .build();

        try{
            kafkaTemplate.send("patient",event.toByteArray());
        
        }catch(Exception e){
            log.error("error sending patient created {}",event);
        }
        
    }
    
}
