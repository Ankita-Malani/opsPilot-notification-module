package com.notify.config;

import java.util.List;
import java.util.Map;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "notifications")
public class NotificationProperties {
    private Teams teams = new Teams();
    private Email email = new Email();

    public Teams getTeams() { return teams; }
    public void setTeams(Teams teams) { this.teams = teams; }
    public Email getEmail() { return email; }
    public void setEmail(Email email) { this.email = email; }

    public static class Teams {
        private String webhookUrl = "";
        private Map<String, Object> card = Map.of();
        public String getWebhookUrl() { return webhookUrl; }
        public void setWebhookUrl(String webhookUrl) { this.webhookUrl = webhookUrl; }
        public Map<String, Object> getCard() { return card; }
        public void setCard(Map<String, Object> card) { this.card = card; }
    }
    public static class Email {
        private String from = "";
        public String getFrom() { return from; }
        public void setFrom(String from) { this.from = from; }
    }
}
