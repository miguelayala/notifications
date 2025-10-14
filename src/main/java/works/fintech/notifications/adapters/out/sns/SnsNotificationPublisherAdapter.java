package works.fintech.notifications.adapters.out.sns;

import works.fintech.notifications.domain.port.out.NotificationPublisherPort;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.sns.SnsClient;
import software.amazon.awssdk.services.sns.model.MessageAttributeValue;
import software.amazon.awssdk.services.sns.model.PublishRequest;

import java.util.Map;
import java.util.stream.Collectors;

@Component
public class SnsNotificationPublisherAdapter implements NotificationPublisherPort {
    private final SnsClient snsClient;

    public SnsNotificationPublisherAdapter(SnsClient snsClient) {
        this.snsClient = snsClient;
    }

    @Override
    public void publishToTopic(String topicArn, String message, Map<String, String> attributes) {
        var builder = PublishRequest.builder().topicArn(topicArn).message(message);
        if (attributes != null && !attributes.isEmpty()) {
            var msgAttrs = attributes.entrySet().stream().collect(Collectors.toMap(
                    Map.Entry::getKey,
                    e -> MessageAttributeValue.builder().dataType("String").stringValue(e.getValue()).build()
            ));
            builder = builder.messageAttributes(msgAttrs);
        }
        snsClient.publish(builder.build());
    }
}
