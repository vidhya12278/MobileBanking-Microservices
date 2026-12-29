
package com.example.banking.account.controller;

import com.example.banking.account.dto.AccountRequest;
import com.example.banking.account.entity.Account;
import com.example.banking.account.service.AccountService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService service;

    public AccountController(AccountService service) {
        this.service = service;
    }

    @PostMapping
    public Account create(
            @Valid @RequestBody AccountRequest request) {

        return service.create(request);
    }

    @GetMapping("/{number}")
    public Account get(@PathVariable String number) {

        return service.get(number);
    }

    @PostMapping("/{number}/debit")
    public Account debit(
            @PathVariable String number,
            @RequestParam BigDecimal amount) {

        return service.debit(number, amount);
    }

    @PostMapping("/{number}/credit")
    public Account credit(
            @PathVariable String number,
            @RequestParam BigDecimal amount) {

        return service.credit(number, amount);
    }
}
