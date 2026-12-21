package com.notify.config;

import java.util.Map;
import lombok.Getter;
import lombok.Setter;
import org.apache.commons.lang3.StringUtils;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "notifications")
public class NotificationProperties {

  private Teams teams = new Teams();
  private Email email = new Email();

  @Getter
  @Setter
  public static class Teams {
    private String webhookUrl = StringUtils.EMPTY;
    private Map<String, Object> card = Map.of();
  }

  @Getter
  @Setter
  public static class Email {
    private String from = StringUtils.EMPTY;
  }
}
