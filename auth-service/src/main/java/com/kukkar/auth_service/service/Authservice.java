package com.kukkar.auth_service.service;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.kukkar.auth_service.DTO.LoginRequestDTO;
import com.kukkar.auth_service.util.JwtUtil;

import io.jsonwebtoken.JwtException;

@Service
public class Authservice {

    private  final  UserService userService;
    private  final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    public Authservice(UserService userService,PasswordEncoder passwordEncoder,JwtUtil jwtUtil){
        this.userService = userService;
        this.passwordEncoder=passwordEncoder;
        this.jwtUtil=jwtUtil;

    }

    //user hit the login req with email,pwd(loginRequestDto)
    public Optional<String> authenticate(LoginRequestDTO loginRequestDTO){
        
        //this is the method that 
        Optional<String> tokenOptional = userService.findByEmail(loginRequestDTO.getEmail())  //check if email present in db 
        .filter(u -> passwordEncoder.matches(loginRequestDTO.getPassword(), u.getPassword())) //step 2 is to verify that password is matching but in db we stored pwd in ecrypted format
        .map(u->jwtUtil.generateToken(u.getEmail(),u.getRole()));  //step3 should be to generate jwt token
        
        //step1 is to find if this user is present in db 
        // Optional<User> user = userService.findByEmail(loginRequestDTO.getEmail());
        //step 2 match the password received to the present in db 
        // boolean res = passwordEncoder.matches(loginRequestDTO.getPassword(), user.get().getPassword());
        //step 3
        //generate jwt 
        // String token  = jwtUtil.generateToken(user.get().getEmail(), user.get().getRole());


        return tokenOptional;


    }

    public boolean validateToken(String token){
        try
        {
            jwtUtil.validateToken(token);
            return true;

        }
        catch(JwtException e)
        {
            return false;

        }

    }
    
}
