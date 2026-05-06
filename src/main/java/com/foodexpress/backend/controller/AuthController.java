package com.foodexpress.backend.controller;

import com.foodexpress.backend.dto.AuthResponse;
import com.foodexpress.backend.dto.LoginRequest;
import com.foodexpress.backend.dto.RegisterRequest;
import com.foodexpress.backend.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
public class AuthController {
    private final AuthService authService;

    @PostMapping("/signup")
    public AuthResponse register(@Valid @RequestBody RegisterRequest request) { return authService.register(request); }

    @PostMapping("/signin")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) { return authService.login(request); }
}
