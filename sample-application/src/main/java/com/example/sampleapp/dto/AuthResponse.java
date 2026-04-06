package com.example.sampleapp.dto;

import java.util.List;

public class AuthResponse {
    private Long userId;
    private String username;
    private List<String> roles;
    private String token;
    private long expiresInMs;

    public AuthResponse(Long userId, String username, List<String> roles, String token, long expiresInMs) {
        this.userId = userId;
        this.username = username;
        this.roles = roles;
        this.token = token;
        this.expiresInMs = expiresInMs;
    }

    public Long getUserId() { return userId; }
    public String getUsername() { return username; }
    public List<String> getRoles() { return roles; }
    public String getToken() { return token; }
    public long getExpiresInMs() { return expiresInMs; }
}
