package com.ayalasolis.notifications.application.service;

import com.ayalasolis.notifications.domain.model.Notification;
import com.ayalasolis.notifications.domain.port.in.DeleteNotificationUseCase;
import com.ayalasolis.notifications.domain.port.in.ListNotificationsUseCase;
import com.ayalasolis.notifications.domain.port.in.MarkAllNotificationsReadUseCase;
import com.ayalasolis.notifications.domain.port.in.MarkNotificationReadUseCase;
import com.ayalasolis.notifications.domain.port.in.*;
import com.ayalasolis.notifications.domain.port.out.NotificationRepositoryPort;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.UUID;

public class NotificationService implements
        ListNotificationsUseCase,
        MarkNotificationReadUseCase,
        MarkAllNotificationsReadUseCase,
        DeleteNotificationUseCase {

    private final NotificationRepositoryPort repository;

    public NotificationService(NotificationRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    public Page<Notification> list(UUID tenantId, UUID userId, Optional<String> type, Pageable pageable) {
        return repository.findByTenantAndUser(tenantId, userId, type, pageable);
    }

    @Override
    public void markRead(UUID tenantId, UUID userId, UUID notificationId) {
        var notif = repository.findByIdTenantAndUser(notificationId, tenantId, userId)
                .orElseThrow(() -> new IllegalArgumentException("Notification not found"));
        notif.markRead();
        repository.save(notif);
    }

    @Override
    public int markAllRead(UUID tenantId, UUID userId) {
        return repository.markAllRead(tenantId, userId);
    }

    @Override
    public void delete(UUID tenantId, UUID userId, UUID notificationId) {
        repository.deleteByIdTenantAndUser(notificationId, tenantId, userId);
    }
}
