package com.tienda.user.controller;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import com.tienda.user.model.jwtClass.AuthResponse;
import com.tienda.user.model.jwtClass.LoginRequest;
import com.tienda.user.model.jwtClass.RegisterRequest;
import com.tienda.user.model.jwtClass.TokenValidationResponse;
import com.tienda.user.service.AuthService;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;


    @PostMapping(value = "login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }


    @PostMapping(value = "register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

    @GetMapping(value = "validate")
    public ResponseEntity<TokenValidationResponse> validateToken(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authorizationHeader,
            @RequestParam(value = "token", required = false) String tokenParam) {
        return ResponseEntity.ok(authService.validateToken(resolveToken(authorizationHeader, tokenParam)));
    }


    //Metodo para validad el token ya sea por header o por parametro
    private String resolveToken(String authorizationHeader, String tokenParam) {
        if (tokenParam != null && !tokenParam.isBlank()) {
            return tokenParam.trim();
        }
        if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
            return authorizationHeader.substring(7);
        }
        return authorizationHeader;
    }

    
    
}
