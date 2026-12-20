package com.notify.service;

import java.util.List;

import com.notify.entity.Notification;
import com.notify.repository.NotificationRepository;
import com.notify.channel.NotificationChannel;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    private final NotificationRepository repository;
    private final List<NotificationChannel> channels;
    public NotificationService(NotificationRepository repository, List<NotificationChannel> channels) {
        this.repository = repository; this.channels = channels;
    }
    public Notification send(String email, String subject, String message) {
        var notification = repository.save(new Notification(email, subject, message));
        try {
            for (var channel : channels) channel.send(notification);
            notification.setStatus("SENT");
        } catch (RuntimeException ex) {
            notification.setStatus("FAILED");
            repository.save(notification);
            throw ex;
        }
        return repository.save(notification);
    }
}
