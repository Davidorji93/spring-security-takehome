# Spring Boot Authentication & Authorization Take-Home

## Overview

This project is a multi-module Spring Boot solution implementing authentication and authorization with a reusable internal security starter.

The solution demonstrates:

- username/password authentication
- BCrypt password hashing
- JWT generation and validation
- role-based authorization
- reusable cross-cutting security concerns packaged as a Spring Boot starter
- sample application consuming the starter
- integration testing with MockMvc

---
Architecture

The solution is split into two modules:

1. core-security-starter

Reusable library containing:

JWT token utilities
JWT authentication filter
auto-configuration
common 401 / 403 handling
standardized API error response
request logging for authenticated access
externalized configuration properties
2. sample-application

Demo application consuming the starter and exposing:

POST /api/auth/login
GET /api/public/health
GET /api/user/me
GET /api/admin/users

Features Implemented

Authentication
Username/password login
BCrypt password hashing
Signed JWT on successful authentication

JWT includes:
userId
username
roles
issuedAt
expiry

Authorization
Public endpoint
Authenticated endpoint
Admin-only endpoint using role-based authorization

Cross-cutting concerns in starter
JWT filter
JWT service
common error response
authentication entry point for 401
access denied handler for 403
request logging
configuration properties


Default Test Users
Admin user
username: admin
password: Admin123!
roles: ROLE_ADMIN, ROLE_USER

Standard user
username: user
password: User123!
roles: ROLE_USER

Build Instructions
git clone 

## Project Structure

spring-security-takehome/
├── pom.xml
├── README.md
├── .gitignore
├── core-security-starter/
│   ├── pom.xml
│   └── src/
│       ├── main/
│       │   ├── java/com/example/securitystarter/
│       │   │   ├── config/
│       │   │   ├── exception/
│       │   │   ├── filter/
│       │   │   ├── model/
│       │   │   └── service/
│       │   └── resources/META-INF/spring/
│       └── test/
└── sample-application/
    ├── pom.xml
    └── src/
        ├── main/
        │   ├── java/com/example/sampleapp/
        │   │   ├── config/
        │   │   ├── controller/
        │   │   ├── dto/
        │   │   ├── entity/
        │   │   ├── repository/
        │   │   ├── security/
        │   │   └── service/
        │   └── resources/
        └── test/