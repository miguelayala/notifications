package com.ayalasolis.notifications.adapters.out.persistence;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface NotificationJpaRepository extends JpaRepository<NotificationJpaEntity, UUID> {
    @Query("""
        SELECT n FROM NotificationJpaEntity n
        WHERE n.tenantId = :tenantId
          AND n.userId = :userId
          AND (:type IS NULL OR n.type = :type)
        ORDER BY n.createdAt DESC
    """)
    Page<NotificationJpaEntity> findByTenantUserAndType(@Param("tenantId") UUID tenantId,
                                                        @Param("userId") UUID userId,
                                                        @Param("type") String type,
                                                        Pageable pageable);

    @Query("""
        SELECT n FROM NotificationJpaEntity n
        WHERE n.id = :id AND n.tenantId = :tenantId AND n.userId = :userId
    """ )
    Optional<NotificationJpaEntity> findByIdTenantAndUser(@Param("id") UUID id,
                                                          @Param("tenantId") UUID tenantId,
                                                          @Param("userId") UUID userId);

    @Modifying
    @Query("""
        UPDATE NotificationJpaEntity n SET n.read = true
        WHERE n.tenantId = :tenantId AND n.userId = :userId AND n.read = false
    """)
    int markAllRead(@Param("tenantId") UUID tenantId, @Param("userId") UUID userId);

    @Modifying
    @Query("""
        DELETE FROM NotificationJpaEntity n
        WHERE n.id = :id AND n.tenantId = :tenantId AND n.userId = :userId
    """)
    void deleteByIdTenantAndUser(@Param("id") UUID id,
                                 @Param("tenantId") UUID tenantId,
                                 @Param("userId") UUID userId);
}
