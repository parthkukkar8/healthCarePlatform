package com.kukkar.patient_service.Model;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


@Entity
@Data
public class Patient {

    //if it  is a  entity it has to has a primary key

    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    private UUID id;

    @NotNull
    private String name;


    @Email
    @NotNull
    @Column(unique=true)
    private String email;


    @NotNull
    private String address;

    @NotNull
    private LocalDate dateOfBirth;


    @NotNull
    private LocalDate registerDate;


    
}
