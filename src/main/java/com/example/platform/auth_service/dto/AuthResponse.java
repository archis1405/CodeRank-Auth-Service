package com.example.platform.auth_service.dto;

import java.util.UUID;

public record AuthResponse(UUID userId, String email, String role, String accessToken) {
}
