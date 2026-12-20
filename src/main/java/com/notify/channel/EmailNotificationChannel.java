package com.notify.channel;

import com.notify.entity.Notification;
import com.notify.config.NotificationProperties;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
public class EmailNotificationChannel implements NotificationChannel {
    private final JavaMailSender mailSender;
    private final NotificationProperties properties;
    public EmailNotificationChannel(JavaMailSender mailSender, NotificationProperties properties) {
        this.mailSender = mailSender; this.properties = properties;
    }
    @Override public String name() { return "email"; }
    @Override public void send(Notification notification) {
        if (notification.getEmail() == null || notification.getEmail().isBlank()) return;
        var mail = new SimpleMailMessage();
        String from = properties.getEmail().getFrom();
        if (from != null && !from.isBlank()) mail.setFrom(from);
        mail.setTo(notification.getEmail()); mail.setSubject(notification.getSubject());
        mail.setText(notification.getMessage());
        mailSender.send(mail);
    }
}
