package com.example.securitystarter.service;

import com.example.securitystarter.model.AuthenticatedUser;

import java.util.Optional;

public interface UserDetailsResolver {
    Optional<AuthenticatedUser> resolveByUsername(String username);
}