
package com.example.banking.account.service;

import com.example.banking.account.dto.AccountRequest;
import com.example.banking.account.entity.Account;
import com.example.banking.account.repository.AccountRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class AccountService {

    private final AccountRepository repository;

    public AccountService(AccountRepository repository) {
        this.repository = repository;
    }

    // Create a new account
    public Account create(AccountRequest request) {

        if (repository.findByAccountNumber(request.accountNumber()).isPresent()) {
            throw new IllegalArgumentException("Account number already exists");
        }

        Account account = new Account(
                request.accountNumber(),
                request.customerName(),
                request.openingBalance()
        );

        return repository.save(account);
    }

    // Get account details
    public Account get(String number) {

        return repository.findByAccountNumber(number)
                .orElseThrow(() ->
                        new IllegalArgumentException("Account not found: " + number)
                );
    }

    // Debit amount from account
    @Transactional
    public Account debit(String number, BigDecimal amount) {

        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        Account account = get(number);

        if (account.getBalance().compareTo(amount) < 0) {
            throw new IllegalArgumentException("Insufficient funds");
        }

        account.setBalance(
                account.getBalance().subtract(amount)
        );

        return repository.save(account);
    }

    // Credit amount to account
    @Transactional
    public Account credit(String number, BigDecimal amount) {

        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        Account account = get(number);

        account.setBalance(
                account.getBalance().add(amount)
        );

        return repository.save(account);
    }
}
