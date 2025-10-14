package com.ayalasolis.notifications.domain.port.in;

import java.util.UUID;

public interface DeleteNotificationUseCase {
    void delete(UUID tenantId, UUID userId, UUID notificationId);
}
