package com.daniel.social_media.services;

import com.daniel.social_media.dto.LoginRequest;
import com.daniel.social_media.repositories.AccountRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final PasswordEncoder passwordEncoder;
    private final AccountRepository accountRepository;

    public AuthService(PasswordEncoder passwordEncoder, AccountRepository accountRepository) {
        this.passwordEncoder = passwordEncoder;
        this.accountRepository = accountRepository;
    }

    public boolean login(LoginRequest request) {
        return this.accountRepository.findByUsername(request.getUsername())
                .map(account -> passwordEncoder.matches(request.getPassword(), account.getPassword()))
                .orElse(false);
    }
}
