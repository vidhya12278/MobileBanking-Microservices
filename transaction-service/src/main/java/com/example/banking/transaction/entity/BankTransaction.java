
package com.example.banking.transaction.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "bank_transactions")
public class BankTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fromAccount;

    private String toAccount;

    @Column(precision = 19, scale = 2)
    private BigDecimal amount;

    private String status;

    private LocalDateTime createdAt = LocalDateTime.now();

    protected BankTransaction() {
    }

    public BankTransaction(
            String from,
            String to,
            BigDecimal amount,
            String status) {

        this.fromAccount = from;
        this.toAccount = to;
        this.amount = amount;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getFromAccount() {
        return fromAccount;
    }

    public String getToAccount() {
        return toAccount;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }
}
