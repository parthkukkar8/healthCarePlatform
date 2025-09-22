package com.kukkar.patient_service.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler{

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String> > handleException (MethodArgumentNotValidException ex){
        Map<String,String>errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(err->errors.put(err.getField(),err.getDefaultMessage()));
        
        return ResponseEntity.badRequest().body(errors);

    }


    @ExceptionHandler(EmailAlreadyExistException.class)
    public ResponseEntity<Map<String,String>>emailAlreadyExistHandler(EmailAlreadyExistException ex){

        Map<String,String>erros = new HashMap<>();

        erros.put("error", ex.getMessage());
        return ResponseEntity.badRequest().body(erros);


    }

    @ExceptionHandler(PatientNotFoundException.class)
    public ResponseEntity<Map<String,String>> patientNotFoundExceptionHandler(PatientNotFoundException ex){

        Map<String,String>errors = new HashMap<>();
        errors.put("message",ex.getMessage());

        return ResponseEntity.badRequest().body(errors);


    }




}