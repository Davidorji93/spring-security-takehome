package com.example.sampleapp.security;

import com.example.securitystarter.model.AuthenticatedUser;
import com.example.securitystarter.service.UserDetailsResolver;
import com.example.sampleapp.repository.AppUserRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class SampleUserDetailsResolver implements UserDetailsResolver {

    private final AppUserRepository repository;

    public SampleUserDetailsResolver(AppUserRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<AuthenticatedUser> resolveByUsername(String username) {
        return repository.findByUsername(username)
                .map(user -> new AuthenticatedUser(
                        user.getId(),
                        user.getUsername(),
                        user.getRoles().stream().toList()
                ));
    }
}