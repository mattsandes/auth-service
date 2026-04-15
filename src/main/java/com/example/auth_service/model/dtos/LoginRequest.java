package com.example.auth_service.model.dtos;

public record LoginRequest(
        String email,
        String password
) {
}
