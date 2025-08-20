package com.daniel.social_media.controllers;

import com.daniel.social_media.dto.AccountCreateRequest;
import com.daniel.social_media.dto.AccountResponse;
import com.daniel.social_media.dto.LoginRequest;
import com.daniel.social_media.services.AccountService;
import com.daniel.social_media.services.AuthService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<Boolean> Login(@RequestBody LoginRequest request) {
        return this.authService.login(request)
                ? ResponseEntity.ok(true)
                : ResponseEntity.status(401).body(false);
    }
}
