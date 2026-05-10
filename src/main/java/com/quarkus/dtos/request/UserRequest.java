package com.quarkus.dtos.request;

import com.quarkus.entities.User;

public record UserRequest(String username, String password) {
    public User toEntity() {
        User user = new User();
        user.setUsername(this.username);
        user.setPassword(this.password);
        return user;
    }
}
