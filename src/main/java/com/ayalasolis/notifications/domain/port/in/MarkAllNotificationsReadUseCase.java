package com.ayalasolis.notifications.domain.port.in;

import java.util.UUID;

public interface MarkAllNotificationsReadUseCase {
    int markAllRead(UUID tenantId, UUID userId);
}
