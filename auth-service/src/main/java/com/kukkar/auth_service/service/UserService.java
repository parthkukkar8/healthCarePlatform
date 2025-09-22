package com.kukkar.auth_service.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.kukkar.auth_service.model.User;
import com.kukkar.auth_service.repository.UserRepository;

@Service
public class UserService {

    private UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository=userRepository;
    }

    public Optional<User> findByEmail(String email){

        return userRepository.findByEmail(email);
        
    }
    
}
