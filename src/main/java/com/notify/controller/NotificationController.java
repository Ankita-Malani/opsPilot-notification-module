package com.notify.controller;

import com.notify.entity.Notification;
import com.notify.service.NotificationService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notifications")
public class NotificationController {
    private final NotificationService service;
    public NotificationController(NotificationService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Notification create(@Valid @RequestBody Request request) {
        return service.send(request.email(), request.subject(), request.message());
    }
    public record Request(@Email @NotBlank String email,
                          @NotBlank String subject,
                          @NotBlank String message) {}
}
