package com.tienda.user.model.jwtClass;

import java.time.Instant;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

//Respuesta de validacion de token
public class TokenValidationResponse {
    private boolean valid;
    private String userId;
    private String email;
    private String role;
    private Instant expiresAt;
    private String message;

    public static TokenValidationResponse valid(String userId, String email, String role, Date expiresAt) {
        return TokenValidationResponse.builder()
            .valid(true)
            .userId(userId)
            .email(email)
            .role(role)
            .expiresAt(expiresAt != null ? expiresAt.toInstant() : null)
            .message("Token valido")
            .build();
    }

    public static TokenValidationResponse invalid(String message) {
        return TokenValidationResponse.builder()
                .valid(false)
                .message(message)
                .build();
    }
}
