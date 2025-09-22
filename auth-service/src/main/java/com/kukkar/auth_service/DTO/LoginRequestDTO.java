package com.kukkar.auth_service.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class LoginRequestDTO {

    @Email(message="enter a valid email")
    @NotBlank(message="email address cant be blank sir")
    private String email;

    @NotBlank(message="password cannot be blank sir!")
    @Size(min=8,message="password must be at least 8 characters long")
    private String password;

    
}
