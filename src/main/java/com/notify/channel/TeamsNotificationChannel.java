package com.notify.channel;

import com.notify.config.NotificationProperties;
import com.notify.entity.Notification;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@RequiredArgsConstructor
@Component
public class TeamsNotificationChannel implements NotificationChannel {
  private final RestClient restClient = RestClient.create();
  private final NotificationProperties properties;

  @Override
  public String name() {
    return "teams";
  }

  @Override
  public void send(Notification notification) {
    String url = properties.getTeams().getWebhookUrl();
    if (url == null || url.isBlank()) return;

    Map<String, Object> template = properties.getTeams().getCard();
    Map<String, Object> card =
        Map.of(
            "type", template.getOrDefault("type", "AdaptiveCard"),
            "version", template.getOrDefault("version", "1.2"),
            "$schema",
                template.getOrDefault(
                    "$schema", "http://adaptivecards.io/schemas/adaptive-card.json"),
            "body",
                List.of(
                    Map.of(
                        "type",
                        "TextBlock",
                        "text",
                        notification.getSubject(),
                        "weight",
                        "Bolder",
                        "wrap",
                        true),
                    Map.of("type", "TextBlock", "text", notification.getMessage(), "wrap", true)));
    Map<String, Object> payload =
        Map.of(
            "type",
            "message",
            "attachments",
            List.of(
                Map.of("contentType", "application/vnd.microsoft.card.adaptive", "content", card)));

    restClient
        .post()
        .uri(url)
        .contentType(MediaType.APPLICATION_JSON)
        .body(payload)
        .retrieve()
        .toBodilessEntity();
  }
}
