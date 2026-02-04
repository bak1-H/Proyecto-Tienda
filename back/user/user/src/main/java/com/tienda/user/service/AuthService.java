package com.tienda.user.service;

import com.tienda.user.model.User;
import com.tienda.user.model.jwtClass.AuthResponse;
import com.tienda.user.model.jwtClass.LoginRequest;
import com.tienda.user.model.jwtClass.RegisterRequest;
import com.tienda.user.model.jwtClass.TokenValidationResponse;
import com.tienda.user.repository.UserRepository;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.JwtException;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
	
    public AuthResponse login(LoginRequest request) {
        String username = resolveUsername(request);
        if (request.getPassword() == null || request.getPassword().isBlank()) {
            throw new IllegalArgumentException("La contrasena es obligatoria");
        }
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, request.getPassword()));
        User user = userRepository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));
        return AuthResponse.builder()
                .token(jwtService.getToken(user))
                .build();
    }

    public AuthResponse register(RegisterRequest request) {
        String name = requireText(request.getName(), "El nombre es obligatorio");
        String email = normalizeEmail(requireText(request.getEmail(), "El correo es obligatorio"));
        String password = requireText(request.getPassword(), "La contrasena es obligatoria");

        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("El correo ya esta registrado");
        }

        User user = User.builder()
                .name(name)
                .email(email)
                .password(passwordEncoder.encode(password))
                .rol(User.RolUser.USER)
                .build();

        User saved = userRepository.save(user);
        return AuthResponse.builder()
                .token(jwtService.getToken(saved))
                .build();
    }

    public TokenValidationResponse validateToken(String token) {
        String cleanedToken = sanitizeToken(token);
        if (cleanedToken == null || cleanedToken.isBlank()) {
            return TokenValidationResponse.invalid("Token ausente");
        }
        try {
            String username = jwtService.extractUsername(cleanedToken);
            if (username == null || username.isBlank()) {
                return TokenValidationResponse.invalid("Token sin usuario asociado");
            }
            User user = userRepository.findByEmail(username)
                    .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));
            boolean valid = jwtService.isTokenValid(cleanedToken, user);
            if (!valid) {
                return TokenValidationResponse.invalid("Token invalido");
            }
            return TokenValidationResponse.valid(
                    user.getId(),
                    user.getEmail(),
                    user.getRol().name(),
                    jwtService.extractExpiration(cleanedToken));
        } catch (JwtException | IllegalArgumentException | UsernameNotFoundException ex) {
            return TokenValidationResponse.invalid("Token invalido");
        }
    }

    private String resolveUsername(LoginRequest request) {
        if (request == null || request.getUsername() == null || request.getUsername().isBlank()) {
            throw new IllegalArgumentException("El usuario o correo es obligatorio");
        }
        return normalizeEmail(request.getUsername());
    }

    private String sanitizeToken(String token) {
        if (token == null) {
            return null;
        }
        String normalized = token.trim();
        if (normalized.startsWith("Bearer ")) {
            return normalized.substring(7).trim();
        }
        return normalized;
    }

    private String requireText(String value, String message) {
        if (value == null) {
            throw new IllegalArgumentException(message);
        }
        String trimmed = value.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException(message);
        }
        return trimmed;
    }

    private String normalizeEmail(String value) {
        return requireText(value, "El correo es obligatorio").toLowerCase();
    }
}
