package works.fintech.notifications.config;

import works.fintech.notifications.adapters.in.web.NotificationController.CreateNotificationHandler;
import works.fintech.notifications.application.service.NotificationService;
import works.fintech.notifications.domain.port.in.*;
import works.fintech.notifications.domain.port.out.NotificationRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {
    @Bean
    public NotificationService notificationService(NotificationRepositoryPort repo) {
        return new NotificationService(repo);
    }

    @Bean public ListNotificationsUseCase listNotificationsUseCase(NotificationService svc) { return svc; }
    @Bean public MarkNotificationReadUseCase markNotificationReadUseCase(NotificationService svc) { return svc; }
    @Bean public MarkAllNotificationsReadUseCase markAllNotificationsReadUseCase(NotificationService svc) { return svc; }
    @Bean public DeleteNotificationUseCase deleteNotificationUseCase(NotificationService svc) { return svc; }

    @Bean
    public CreateNotificationHandler createNotificationHandler(NotificationRepositoryPort repo) {
        return new CreateNotificationHandler(repo);
    }
}
