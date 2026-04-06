package com.example.securitystarter.exception;

import com.example.securitystarter.model.ApiErrorResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;

import java.time.Instant;

public class CustomAuthenticationEntryPoint implements AuthenticationEntryPoint {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void commence(HttpServletRequest request,
                         HttpServletResponse response,
                         AuthenticationException authException) {
        try {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType(MediaType.APPLICATION_JSON_VALUE);

            ApiErrorResponse body = new ApiErrorResponse(
                    Instant.now(),
                    401,
                    "Unauthorized",
                    "Authentication is required to access this resource",
                    request.getRequestURI()
            );

            response.getWriter().write(objectMapper.writeValueAsString(body));
        } catch (Exception ignored) {
        }
    }
}