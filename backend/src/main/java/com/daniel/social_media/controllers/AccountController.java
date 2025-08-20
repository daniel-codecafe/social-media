package com.daniel.social_media.controllers;

import com.daniel.social_media.dto.AccountCreateRequest;
import com.daniel.social_media.dto.AccountResponse;
import com.daniel.social_media.services.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("accounts")
@CrossOrigin(origins = "*")
public class AccountController {

    private final AccountService accountService;

    @Autowired
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/{id}")
    public AccountResponse getAccount(@PathVariable Long id) {
        return this.accountService.findById(id).orElseThrow();
    }

    @PostMapping
    public ResponseEntity<String> createAccount(@RequestBody AccountCreateRequest request) {
        this.accountService.createAccount(request);
        return ResponseEntity.ok().build();
    }
}
