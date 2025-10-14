package com.ayalasolis.notifications.domain.port.in;

import java.util.UUID;

public interface MarkNotificationReadUseCase {
    void markRead(UUID tenantId, UUID userId, UUID notificationId);
}
