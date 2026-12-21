# Opspilot Notification  Module (Java 25 / Spring Boot)

A small REST API that persists a notification using JPA/H2 and delivers it through independently implemented channels: Microsoft Teams incoming webhook and SMTP email. Channel implementations satisfy `NotificationChannel`, so additional destinations can be added without changing the service.

## Requirements

- JDK 25
- Maven 3.9+

## Configure and run

```powershell
$env:TEAMS_WEBHOOK_URL = 'https://teams-incoming-webhook'
$env:NOTIFICATION_FROM = 'ankita.malani@cgi.com'
$env:HOST = 'smtp.cgi.com'
$env:PORT = '587'
$env:USERNAME = 'smtp-user'
$env:PASSWORD = 'smtp-password'
$env:AUTH = 'true'
$env:STARTTLS = 'true'
mvn spring-boot:run
```

Teams Adaptive Card template settings (`type`, `version`, `$schema`) are in `src/main/resources/application.yml`. The service inserts the notification subject and message as content. Keep webhook and SMTP credentials out of source control.

## Send a notification

```powershell
Invoke-RestMethod -Method Post -Uri http://localhost:8080/opspilot/notifications `
  -ContentType 'application/json' `
  -Body '{"email":"ankita.malani@cgi.com","subject":"Test 1","message":"A Test notification."}'
```

The response contains the database ID and delivery status (`SENT` or `FAILED`). H2 stores data under `./data/notifications`.
