package com.daniel.social_media.services;

import com.daniel.social_media.dto.AccountCreateRequest;
import com.daniel.social_media.dto.AccountResponse;
import com.daniel.social_media.models.Account;
import com.daniel.social_media.repositories.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class AccountService {

    private final PasswordEncoder passwordEncoder;
    private final AccountRepository accountRepository;

    @Autowired
    public AccountService(PasswordEncoder passwordEncoder, AccountRepository accountRepository) {
        this.passwordEncoder = passwordEncoder;
        this.accountRepository = accountRepository;
    }

    public AccountResponse toDto(Account account) {
        return new AccountResponse(
                account.getId(),
                account.getUsername(),
                account.getDisplayName(),
                account.getCreationDate());
    }

    public void createAccount(AccountCreateRequest request) {
        Account account = new Account();
        account.setUsername(request.username());

        String hashed = passwordEncoder.encode(request.password());
        account.setPassword(hashed);

        account.setDisplayName(request.displayName());
        account.setCreationDate(OffsetDateTime.now());
        accountRepository.save(account);
    }

    public List<AccountResponse> findAll() {
        return this.accountRepository.findAll()
                .stream()
                .map(this::toDto)
                .toList();
    }

    public Optional<AccountResponse> findById(Long id) {
        return this.accountRepository.findById(id)
                .map(this::toDto);
    }
}
