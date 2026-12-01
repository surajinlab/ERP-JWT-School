package com.example.auth.dto;

public record AuthResponse(
        String message,
        String username,
        String role,
        String token
) {}