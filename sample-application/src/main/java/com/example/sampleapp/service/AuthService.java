package com.example.sampleapp.service;

import com.example.securitystarter.config.CoreSecurityProperties;
import com.example.securitystarter.model.AuthenticatedUser;
import com.example.securitystarter.service.JwtService;
import com.example.sampleapp.dto.AuthRequest;
import com.example.sampleapp.dto.AuthResponse;
import com.example.sampleapp.entity.AppUser;
import com.example.sampleapp.repository.AppUserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AppUserRepository repository;
    private final JwtService jwtService;
    private final CoreSecurityProperties properties;

    public AuthService(AuthenticationManager authenticationManager,
                       AppUserRepository repository,
                       JwtService jwtService,
                       CoreSecurityProperties properties) {
        this.authenticationManager = authenticationManager;
        this.repository = repository;
        this.jwtService = jwtService;
        this.properties = properties;
    }

    public AuthResponse login(AuthRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        AppUser user = repository.findByUsername(request.getUsername())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        AuthenticatedUser authenticatedUser = new AuthenticatedUser(
                user.getId(),
                user.getUsername(),
                user.getRoles().stream().toList()
        );

        String token = jwtService.generateToken(authenticatedUser);

        return new AuthResponse(
                user.getId(),
                user.getUsername(),
                user.getRoles().stream().toList(),
                token,
                properties.getJwtExpirationMs()
        );
    }
}