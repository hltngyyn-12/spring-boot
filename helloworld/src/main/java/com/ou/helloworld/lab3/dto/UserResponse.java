package com.ou.helloworld.lab3.dto;

import com.ou.helloworld.lab3.model.User;

public record UserResponse(
    Long id,
    String username,
    String email,
    String fullName,
    String createdAt
) {
    public static UserResponse fromUser(User user) {
        return new UserResponse(
            user.getId(),
            user.getUsername(),
            user.getEmail(),
            user.getFullName(),
            user.getCreatedAt().toString()
        );
    }
}
