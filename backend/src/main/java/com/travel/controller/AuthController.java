package com.travel.controller;

import com.travel.dto.*;
import com.travel.entity.User;
import com.travel.service.AuthService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ApiResponse<UserResponse> register(@Validated @RequestBody RegisterRequest request) {
        User user = authService.register(request);
        return ApiResponse.ok(UserResponse.from(user));
    }

    @PostMapping("/login")
    public ApiResponse<UserResponse> login(@Validated @RequestBody LoginRequest request) {
        User user = authService.login(request);
        return ApiResponse.ok(UserResponse.from(user));
    }
}
