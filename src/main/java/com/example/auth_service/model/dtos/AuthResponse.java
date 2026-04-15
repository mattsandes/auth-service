package com.example.auth_service.model.dtos;

public record AuthResponse(
        String token,
        String email,
        String name
) {
}
