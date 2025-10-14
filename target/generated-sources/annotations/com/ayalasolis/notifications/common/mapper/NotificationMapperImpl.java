package com.ayalasolis.notifications.common.mapper;

import com.ayalasolis.notifications.adapters.out.persistence.NotificationJpaEntity;
import com.ayalasolis.notifications.domain.model.Notification;
import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-14T18:39:30-0300",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Amazon.com Inc.)"
)
@Component
public class NotificationMapperImpl implements NotificationMapper {

    @Override
    public Notification toDomain(NotificationJpaEntity entity) {
        if ( entity == null ) {
            return null;
        }

        Map<String, Object> data = null;
        UUID id = null;
        UUID tenantId = null;
        UUID userId = null;
        String type = null;
        String title = null;
        String body = null;
        boolean read = false;
        Instant createdAt = null;

        Map<String, Object> map = entity.getData();
        if ( map != null ) {
            data = new LinkedHashMap<String, Object>( map );
        }
        id = entity.getId();
        tenantId = entity.getTenantId();
        userId = entity.getUserId();
        type = entity.getType();
        title = entity.getTitle();
        body = entity.getBody();
        read = entity.isRead();
        createdAt = entity.getCreatedAt();

        Notification notification = new Notification( id, tenantId, userId, type, title, body, data, read, createdAt );

        return notification;
    }

    @Override
    public NotificationJpaEntity toEntity(Notification domain) {
        if ( domain == null ) {
            return null;
        }

        NotificationJpaEntity notificationJpaEntity = new NotificationJpaEntity();

        notificationJpaEntity.setId( domain.getId() );
        notificationJpaEntity.setTenantId( domain.getTenantId() );
        notificationJpaEntity.setUserId( domain.getUserId() );
        notificationJpaEntity.setType( domain.getType() );
        notificationJpaEntity.setTitle( domain.getTitle() );
        notificationJpaEntity.setBody( domain.getBody() );
        Map<String, Object> map = domain.getData();
        if ( map != null ) {
            notificationJpaEntity.setData( new LinkedHashMap<String, Object>( map ) );
        }
        notificationJpaEntity.setRead( domain.isRead() );
        notificationJpaEntity.setCreatedAt( domain.getCreatedAt() );

        return notificationJpaEntity;
    }
}
