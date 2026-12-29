
package com.example.banking.transaction.service;

import com.example.banking.transaction.client.AccountClient;
import com.example.banking.transaction.dto.TransferRequest;
import com.example.banking.transaction.entity.BankTransaction;
import com.example.banking.transaction.event.TransferEvent;
import com.example.banking.transaction.repository.TransactionRepository;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    private final AccountClient accountClient;
    private final TransactionRepository repository;
    private final KafkaTemplate<String, TransferEvent> kafka;

    public TransactionService(
            AccountClient c,
            TransactionRepository r,
            KafkaTemplate<String, TransferEvent> k) {

        accountClient = c;
        repository = r;
        kafka = k;
    }

    public BankTransaction transfer(TransferRequest req) {

        if (req.fromAccount().equals(req.toAccount())) {
            throw new IllegalArgumentException(
                    "Source and destination accounts must differ"
            );
        }

        // Demo orchestration: debit then credit.
        // Production systems should use a saga/outbox and idempotency.

        accountClient.debit(req.fromAccount(), req.amount());

        try {
            accountClient.credit(req.toAccount(), req.amount());
        } catch (RuntimeException ex) {
            accountClient.credit(req.fromAccount(), req.amount());
            throw ex;
        }

        BankTransaction saved = repository.save(
                new BankTransaction(
                        req.fromAccount(),
                        req.toAccount(),
                        req.amount(),
                        "SUCCESS"
                )
        );

        kafka.send(
                "bank-transfer-events",
                saved.getId().toString(),
                new TransferEvent(
                        saved.getId(),
                        saved.getFromAccount(),
                        saved.getToAccount(),
                        saved.getAmount(),
                        saved.getStatus()
                )
        );

        return saved;
    }

    public List<BankTransaction> history(String account) {
        return repository.findByFromAccountOrToAccount(
                account,
                account
        );
    }

    public List<BankTransaction> largeTransfers(String account) {
        return history(account)
                .stream()
                .filter(t -> t.getAmount().compareTo(
                        new java.math.BigDecimal("10000")
                ) >= 0)
                .toList();
    }
}
