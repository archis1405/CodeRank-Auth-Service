package com.example.platform.auth_service.dto;

import com.example.platform.auth_service.model.UserAccount;

import java.time.Instant;
import java.util.UUID;

public record UserResponse(UUID id, String email, String role, Instant createdAt) {
    public static UserResponse from(UserAccount user) {
        return new UserResponse(user.getId(), user.getEmail(), user.getRole(), user.getCreatedAt());
    }
}
