package com.ayalasolis.notifications.domain.model;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public class Notification {
    private UUID id;
    private UUID tenantId;
    private UUID userId;
    private String type;
    private String title;
    private String body;
    private Map<String, Object> data;
    private boolean read;
    private Instant createdAt;

    public Notification(UUID id, UUID tenantId, UUID userId, String type, String title, String body,
                        Map<String, Object> data, boolean read, Instant createdAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.userId = userId;
        this.type = type;
        this.title = title;
        this.body = body;
        this.data = data;
        this.read = read;
        this.createdAt = createdAt;
    }

    public void markRead() { this.read = true; }

    public UUID getId() { return id; }
    public UUID getTenantId() { return tenantId; }
    public UUID getUserId() { return userId; }
    public String getType() { return type; }
    public String getTitle() { return title; }
    public String getBody() { return body; }
    public Map<String, Object> getData() { return data; }
    public boolean isRead() { return read; }
    public Instant getCreatedAt() { return createdAt; }
}
