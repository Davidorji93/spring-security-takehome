package com.example.securitystarter.model;

import java.util.List;

public class AuthenticatedUser {
    private final Long userId;
    private final String username;
    private final List<String> roles;

    public AuthenticatedUser(Long userId, String username, List<String> roles) {
        this.userId = userId;
        this.username = username;
        this.roles = roles;
    }

    public Long getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public List<String> getRoles() {
        return roles;
    }
}