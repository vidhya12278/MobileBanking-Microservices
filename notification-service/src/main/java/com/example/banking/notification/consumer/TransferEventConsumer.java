
package com.example.banking.notification.consumer;

import com.example.banking.notification.entity.Notification;
import com.example.banking.notification.event.TransferEvent;
import com.example.banking.notification.repository.NotificationRepository;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class TransferEventConsumer {

    private final NotificationRepository repository;

    public TransferEventConsumer(NotificationRepository r) {
        this.repository = r;
    }

    // Listen for bank transfer events
    @KafkaListener(
            topics = "bank-transfer-events",
            groupId = "notification-service"
    )
    public void consume(TransferEvent event) {

        String message = "Transfer "
                + event.transactionId()
                + " completed: "
                + event.amount()
                + " from "
                + event.fromAccount()
                + " to "
                + event.toAccount();

        repository.save(
                new Notification(event.transactionId(), message)
        );
    }
}
