package works.fintech.notifications.domain.port.in;

import works.fintech.notifications.domain.model.Notification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;
import java.util.UUID;

public interface ListNotificationsUseCase {
    Page<Notification> list(UUID tenantId, UUID userId, Optional<String> type, Pageable pageable);
}
