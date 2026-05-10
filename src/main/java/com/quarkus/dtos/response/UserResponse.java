package com.quarkus.dtos.response;

import java.time.LocalDateTime;

import com.quarkus.entities.User;

public record UserResponse(Long id, String username, LocalDateTime createdAt, LocalDateTime updatedAt) {
    public static UserResponse fromEntity(User entity) {
        return new UserResponse(entity.getId(), entity.getUsername(), entity.getCreateAt(), entity.getUpdatedAt());
    }
}
