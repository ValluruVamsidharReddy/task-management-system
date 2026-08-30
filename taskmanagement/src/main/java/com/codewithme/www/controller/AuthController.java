package com.codewithme.www.controller;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import com.codewithme.www.dto.AuthResponse;
import com.codewithme.www.dto.LoginRequest;
import com.codewithme.www.dto.RegisterRequest;
import com.codewithme.www.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public String register(@Valid @RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }
}