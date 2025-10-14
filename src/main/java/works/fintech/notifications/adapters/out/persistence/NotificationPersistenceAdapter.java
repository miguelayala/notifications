package works.fintech.notifications.adapters.out.persistence;

import works.fintech.notifications.common.mapper.NotificationMapper;
import works.fintech.notifications.domain.model.Notification;
import works.fintech.notifications.domain.port.out.NotificationRepositoryPort;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Component
@Transactional
public class NotificationPersistenceAdapter implements NotificationRepositoryPort {
    private final NotificationJpaRepository jpaRepository;
    private final NotificationMapper mapper;

    public NotificationPersistenceAdapter(NotificationJpaRepository jpaRepository, NotificationMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Notification> findByTenantAndUser(UUID tenantId, UUID userId, java.util.Optional<String> type, Pageable pageable) {
        var page = jpaRepository.findByTenantUserAndType(tenantId, userId, type.orElse(null), pageable);
        return page.map(mapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public java.util.Optional<Notification> findByIdTenantAndUser(UUID id, UUID tenantId, UUID userId) {
        return jpaRepository.findByIdTenantAndUser(id, tenantId, userId).map(mapper::toDomain);
    }

    @Override
    public void save(Notification notification) {
        jpaRepository.save(mapper.toEntity(notification));
    }

    @Override
    public int markAllRead(UUID tenantId, UUID userId) {
        return jpaRepository.markAllRead(tenantId, userId);
    }

    @Override
    public void deleteByIdTenantAndUser(UUID id, UUID tenantId, UUID userId) {
        jpaRepository.deleteByIdTenantAndUser(id, tenantId, userId);
    }
}
