
package com.example.banking.notification.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long transactionId;

    private String message;

    private LocalDateTime createdAt = LocalDateTime.now();

    // Default constructor required by JPA
    protected Notification() {
    }

    // Parameterized constructor
    public Notification(Long id, String message) {
        this.transactionId = id;
        this.message = message;
    }

    // Getter methods
    public Long getId() {
        return id;
    }

    public Long getTransactionId() {
        return transactionId;
    }

    public String getMessage() {
        return message;
    }
}
