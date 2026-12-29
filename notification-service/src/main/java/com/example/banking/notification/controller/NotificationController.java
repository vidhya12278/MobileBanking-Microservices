
package com.example.banking.notification.controller;

import com.example.banking.notification.entity.Notification;
import com.example.banking.notification.repository.NotificationRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationRepository repository;

    public NotificationController(NotificationRepository r) {
        this.repository = r;
    }

    // Get all notifications
    @GetMapping
    public List<Notification> all() {

        return repository.findAll();
    }
}
