package com.notify.channel;

import com.notify.entity.Notification;

public interface NotificationChannel {

  String name();

  void send(Notification notification);
}
