package com.notify.channel;

import com.notify.entity.Notification;

/** A delivery destination. Implementations should report delivery failures with an exception. */
public interface NotificationChannel {
    String name();
    void send(Notification notification);
}
