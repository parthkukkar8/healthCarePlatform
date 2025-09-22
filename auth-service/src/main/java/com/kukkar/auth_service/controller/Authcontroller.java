package com.kukkar.auth_service.controller;

import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import com.kukkar.auth_service.DTO.LoginRequestDTO;
import com.kukkar.auth_service.DTO.LoginResponseDTO;
import com.kukkar.auth_service.service.Authservice;

import io.swagger.v3.oas.annotations.Operation;


@RestController
public class Authcontroller {
    private Authservice authservice;

    public Authcontroller(Authservice authservice){
        this.authservice=authservice;

    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequestDTO){

        Optional<String>tokenOptional = authservice.authenticate(loginRequestDTO);
        if(tokenOptional.isEmpty()){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        String token = tokenOptional.get();
        return ResponseEntity.ok(new LoginResponseDTO(token));


    }

    @Operation(summary="Vaildate token")
    @GetMapping("/validate")
    public ResponseEntity<Void> validateToken(@RequestHeader("Authorization")String authHeader){

        //headre should be like 
        //Authorization: Bearer <token>

        if(authHeader==null || !authHeader.startsWith("Bearer ")){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        return authservice.validateToken(authHeader.substring(7))
        ?ResponseEntity.status(HttpStatus.OK).build()
        :ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();

    }


    
}
