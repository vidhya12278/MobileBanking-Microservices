package com.example.banking.account.service;

import com.example.banking.account.dto.AccountRequest;
import com.example.banking.account.entity.Account;
import com.example.banking.account.repository.AccountRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccountServiceTest {

    @Mock
    AccountRepository repository;

    @InjectMocks
    AccountService service;

    @Test
    void createAccountSavesOpeningBalance() {

        var req = new AccountRequest(
                "1001",
                "Asha",
                new BigDecimal("5000")
        );

        when(repository.findByAccountNumber("1001"))
                .thenReturn(Optional.empty());

        when(repository.save(any(Account.class)))
                .thenAnswer(i -> i.getArgument(0));

        assertEquals(
                new BigDecimal("5000"),
                service.create(req).getBalance()
        );
    }

    @Test
    void debitRejectsInsufficientFunds() {

        Account a = new Account(
                "1001",
                "Asha",
                new BigDecimal("100")
        );

        when(repository.findByAccountNumber("1001"))
                .thenReturn(Optional.of(a));

        assertThrows(
                IllegalArgumentException.class,
                () -> service.debit("1001", new BigDecimal("200"))
        );
    }
}