package com.ayalasolis.notifications.application.service;

import com.ayalasolis.notifications.domain.model.Notification;
import com.ayalasolis.notifications.domain.port.out.NotificationRepositoryPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.time.Instant;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NotificationServiceTest {
    @Mock NotificationRepositoryPort repo;
    @InjectMocks NotificationService service;

    private final UUID TENANT = UUID.randomUUID();
    private final UUID USER = UUID.randomUUID();
    private final UUID ID = UUID.randomUUID();

    @Test
    void markRead_updatesEntity() {
        var notif = new Notification(ID, TENANT, USER, "ALERT", "t","b", Map.of(), false, Instant.now());
        when(repo.findByIdTenantAndUser(ID, TENANT, USER)).thenReturn(Optional.of(notif));

        service.markRead(TENANT, USER, ID);

        assertTrue(notif.isRead());
        verify(repo).save(notif);
    }

    @Test
    void list_invokesRepoWithFilter() {
        when(repo.findByTenantAndUser(eq(TENANT), eq(USER), eq(Optional.of("ALERT")), any()))
                .thenReturn(Page.empty());

        var page = service.list(TENANT, USER, Optional.of("ALERT"), PageRequest.of(0, 10));

        assertNotNull(page);
    }
}
