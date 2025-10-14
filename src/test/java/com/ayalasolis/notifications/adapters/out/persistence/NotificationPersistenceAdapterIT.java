package com.ayalasolis.notifications.adapters.out.persistence;

import com.ayalasolis.notifications.common.mapper.NotificationMapper;
import com.ayalasolis.notifications.domain.model.Notification;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.time.Instant;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@Testcontainers
class NotificationPersistenceAdapterIT {
    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16")
            .withDatabaseName("testdb")
            .withUsername("test")
            .withPassword("test");

    @DynamicPropertySource
    static void props(DynamicPropertyRegistry r) {
        r.add("spring.datasource.url", postgres::getJdbcUrl);
        r.add("spring.datasource.username", postgres::getUsername);
        r.add("spring.datasource.password", postgres::getPassword);
        r.add("spring.liquibase.enabled", () -> true);
        r.add("spring.liquibase.change-log", () -> "classpath:/db/changelog/db.changelog-master.yml");
        r.add("spring.jpa.hibernate.ddl-auto", () -> "none");
    }

    @Autowired NotificationJpaRepository jpa;
    @Autowired NotificationMapper mapper;

    @Test
    void save_and_fetch() {
        var adapter = new NotificationPersistenceAdapter(jpa, mapper);
        var id = UUID.randomUUID();
        var tenant = UUID.randomUUID();
        var user = UUID.randomUUID();

        var n = new Notification(id, tenant, user, "PROMO", "title", "body", Map.of("k","v"), false, Instant.now());
        adapter.save(n);

        var page = adapter.findByTenantAndUser(tenant, user, Optional.empty(), PageRequest.of(0, 20));
        assertEquals(1, page.getTotalElements());
    }
}
