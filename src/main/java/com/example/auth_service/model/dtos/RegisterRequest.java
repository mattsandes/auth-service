package com.example.auth_service.model.dtos;

public record RegisterRequest(
        String name,
        String email,
        String password) {
}
