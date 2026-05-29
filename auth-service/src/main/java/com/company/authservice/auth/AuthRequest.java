package com.company.authservice.auth;

public record AuthRequest (
        String username,
        String password
) {
}
