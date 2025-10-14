package works.fintech.notifications.common.mapper;

import works.fintech.notifications.adapters.out.persistence.NotificationJpaEntity;
import works.fintech.notifications.config.MapStructConfig;
import works.fintech.notifications.domain.model.Notification;
import org.mapstruct.Mapper;

@Mapper(config = MapStructConfig.class)
public interface NotificationMapper {
    Notification toDomain(NotificationJpaEntity entity);
    NotificationJpaEntity toEntity(Notification domain);
}
