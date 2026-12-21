package com.notify.config;

import java.util.List;
import java.util.Map;

import ch.qos.logback.core.util.StringCollectionUtil;
import lombok.Data;
import lombok.Getter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "notifications")
public class NotificationProperties {
    private Teams teams = new Teams();
    private Email email = new Email();

    @Data
    public static class Teams {
        private String webhookUrl = "";
        private Map<String, Object> card = Map.of();

    }

    @Data
    public static class Email {
        private String from = "";
    }
}
