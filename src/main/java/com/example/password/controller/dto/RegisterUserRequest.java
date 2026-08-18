package com.example.password.controller.dto;

import com.example.password.validation.StrongPassword;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterUserRequest(
        @NotBlank @Size(max = 120) String name,
        @NotBlank @Email @Size(max = 180) String email,
        @StrongPassword String password
) {
    @Override
    public String toString() {
        return "RegisterUserRequest{name=" + name + ", email=" + email + "}";
    }
}
