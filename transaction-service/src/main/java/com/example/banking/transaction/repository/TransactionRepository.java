
package com.example.banking.transaction.repository;

import com.example.banking.transaction.entity.BankTransaction;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository
        extends JpaRepository<BankTransaction, Long> {

    List<BankTransaction> findByFromAccountOrToAccount(
            String from,
            String to
    );
}
