package com.ayalasolis.notifications.config;

import com.ayalasolis.notifications.adapters.in.web.NotificationController.CreateNotificationHandler;
import com.ayalasolis.notifications.application.service.NotificationService;
import com.ayalasolis.notifications.domain.port.in.DeleteNotificationUseCase;
import com.ayalasolis.notifications.domain.port.in.ListNotificationsUseCase;
import com.ayalasolis.notifications.domain.port.in.MarkAllNotificationsReadUseCase;
import com.ayalasolis.notifications.domain.port.in.MarkNotificationReadUseCase;
import com.ayalasolis.notifications.domain.port.in.*;
import com.ayalasolis.notifications.domain.port.out.NotificationRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {
    @Bean
    public NotificationService notificationService(NotificationRepositoryPort repo) {
        return new NotificationService(repo);
    }

/*  @Bean public ListNotificationsUseCase listNotificationsUseCase(NotificationService svc) { return svc; }
    @Bean public MarkNotificationReadUseCase markNotificationReadUseCase(NotificationService svc) { return svc; }
    @Bean public MarkAllNotificationsReadUseCase markAllNotificationsReadUseCase(NotificationService svc) { return svc; }
    @Bean public DeleteNotificationUseCase deleteNotificationUseCase(NotificationService svc) { return svc; }*/

    @Bean
    public CreateNotificationHandler createNotificationHandler(NotificationRepositoryPort repo) {
        return new CreateNotificationHandler(repo);
    }
}
