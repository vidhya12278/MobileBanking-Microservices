
package com.example.banking.transaction.controller;

import com.example.banking.transaction.dto.TransferRequest;
import com.example.banking.transaction.entity.BankTransaction;
import com.example.banking.transaction.service.TransactionService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    // Transfer money between accounts
    @PostMapping("/transfer")
    public BankTransaction transfer(
            @Valid @RequestBody TransferRequest request) {

        return service.transfer(request);
    }

    // Get transaction history for an account
    @GetMapping("/history/{account}")
    public List<BankTransaction> history(
            @PathVariable String account) {

        return service.history(account);
    }

    // Get large transfers for an account
    @GetMapping("/large/{account}")
    public List<BankTransaction> large(
            @PathVariable String account) {

        return service.largeTransfers(account);
    }
}
