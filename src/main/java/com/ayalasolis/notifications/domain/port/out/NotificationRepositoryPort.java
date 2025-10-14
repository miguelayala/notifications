package com.ayalasolis.notifications.domain.port.out;

import com.ayalasolis.notifications.domain.model.Notification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.UUID;

public interface NotificationRepositoryPort {
    Page<Notification> findByTenantAndUser(UUID tenantId, UUID userId, Optional<String> type, Pageable pageable);
    java.util.Optional<Notification> findByIdTenantAndUser(UUID id, UUID tenantId, UUID userId);
    void save(Notification notification);
    int markAllRead(UUID tenantId, UUID userId);
    void deleteByIdTenantAndUser(UUID id, UUID tenantId, UUID userId);
}
