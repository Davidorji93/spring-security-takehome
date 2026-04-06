package com.example.securitystarter.config;

import com.example.securitystarter.exception.CustomAccessDeniedHandler;
import com.example.securitystarter.exception.CustomAuthenticationEntryPoint;
import com.example.securitystarter.filter.JwtAuthenticationFilter;
import com.example.securitystarter.filter.RequestLoggingFilter;
import com.example.securitystarter.service.JwtService;
import com.example.securitystarter.service.UserDetailsResolver;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SecurityBeansConfig {

    @Bean
    public JwtService jwtService(CoreSecurityProperties properties) {
        return new JwtService(properties);
    }

    @Bean
    public JwtAuthenticationFilter jwtAuthenticationFilter(JwtService jwtService,
                                                           UserDetailsResolver userDetailsResolver) {
        return new JwtAuthenticationFilter(jwtService, userDetailsResolver);
    }

    @Bean
    public RequestLoggingFilter requestLoggingFilter() {
        return new RequestLoggingFilter();
    }

    @Bean
    public CustomAuthenticationEntryPoint customAuthenticationEntryPoint() {
        return new CustomAuthenticationEntryPoint();
    }

    @Bean
    public CustomAccessDeniedHandler customAccessDeniedHandler() {
        return new CustomAccessDeniedHandler();
    }
}