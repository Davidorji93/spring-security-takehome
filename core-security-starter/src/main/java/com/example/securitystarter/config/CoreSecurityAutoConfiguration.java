package com.example.securitystarter.config;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Import;

@AutoConfiguration
@EnableConfigurationProperties(CoreSecurityProperties.class)
@Import(SecurityBeansConfig.class)
public class CoreSecurityAutoConfiguration {
}