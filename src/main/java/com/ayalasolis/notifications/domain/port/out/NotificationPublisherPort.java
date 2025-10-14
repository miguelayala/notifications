package com.ayalasolis.notifications.domain.port.out;

import java.util.Map;

public interface NotificationPublisherPort {
    void publishToTopic(String topicArn, String message, Map<String, String> attributes);
}
