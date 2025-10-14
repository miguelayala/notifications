package com.ayalasolis.notifications.common.mapper;

import com.ayalasolis.notifications.adapters.out.persistence.NotificationJpaEntity;
import com.ayalasolis.notifications.config.MapStructConfig;
import com.ayalasolis.notifications.domain.model.Notification;
import org.mapstruct.Mapper;

@Mapper(config = MapStructConfig.class)
public interface NotificationMapper {
    Notification toDomain(NotificationJpaEntity entity);
    NotificationJpaEntity toEntity(Notification domain);
}
