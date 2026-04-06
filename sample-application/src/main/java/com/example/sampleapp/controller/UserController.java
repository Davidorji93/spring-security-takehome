package com.example.sampleapp.controller;

import com.example.sampleapp.dto.UserResponse;
import com.example.sampleapp.entity.AppUser;
import com.example.sampleapp.repository.AppUserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private final AppUserRepository repository;

    public UserController(AppUserRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/api/user/me")
    public UserResponse me(Authentication authentication) {
        String username = authentication.getName();

        AppUser user = repository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        return new UserResponse(user.getId(), user.getUsername(), user.getRoles().stream().toList());
    }
}