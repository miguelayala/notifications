package com.ayalasolis.notifications.adapters.in.web;

import com.ayalasolis.notifications.domain.port.in.DeleteNotificationUseCase;
import com.ayalasolis.notifications.domain.port.in.ListNotificationsUseCase;
import com.ayalasolis.notifications.domain.port.in.MarkAllNotificationsReadUseCase;
import com.ayalasolis.notifications.domain.port.in.MarkNotificationReadUseCase;
import com.ayalasolis.notifications.domain.port.out.NotificationRepositoryPort;
import com.ayalasolis.notifications.domain.model.Notification;
import com.ayalasolis.notifications.domain.port.in.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Tag(name = "Notifications", description = "User notifications APIs")
@RestController
@RequestMapping("/api/v1/notifications")
public class NotificationController {
    private final ListNotificationsUseCase listUC;
    private final MarkNotificationReadUseCase markReadUC;
    private final MarkAllNotificationsReadUseCase markAllReadUC;
    private final DeleteNotificationUseCase deleteUC;
    private final CreateNotificationHandler createHandler;

    public NotificationController(ListNotificationsUseCase listUC,
                                  MarkNotificationReadUseCase markReadUC,
                                  MarkAllNotificationsReadUseCase markAllReadUC,
                                  DeleteNotificationUseCase deleteUC,
                                  CreateNotificationHandler createHandler) {
        this.listUC = listUC;
        this.markReadUC = markReadUC;
        this.markAllReadUC = markAllReadUC;
        this.deleteUC = deleteUC;
        this.createHandler = createHandler;
    }

    @Operation(summary = "List notifications", description = "Paginated list filtered by tenant, user and optional type")
    @GetMapping
    public NotificationListResponseDTO list(@RequestParam UUID tenantId,
                                            @RequestParam UUID userId,
                                            @RequestParam(required = false) String type,
                                            @RequestParam(defaultValue = "0") int page,
                                            @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size);
        var result = listUC.list(tenantId, userId, Optional.ofNullable(type), pageable);
        var content = result.getContent().stream().map(this::toDTO).toList();
        return new NotificationListResponseDTO(
                result.getTotalElements(), result.getTotalPages(), result.getNumber(), result.getSize(), content);
    }

    @Operation(summary = "Mark notification as read")
    @PatchMapping("/<built-in function id>/read")
    public void markRead(@PathVariable UUID id, @Valid @RequestBody MarkReadRequestDTO req) {
        markReadUC.markRead(req.tenantId(), req.userId(), id);
    }

    @Operation(summary = "Mark all notifications as read")
    @PatchMapping("/read-all")
    public int markAllRead(@RequestParam UUID tenantId, @RequestParam UUID userId) {
        return markAllReadUC.markAllRead(tenantId, userId);
    }

    @Operation(summary = "Delete a notification")
    @DeleteMapping("/<built-in function id>")
    public void delete(@PathVariable UUID id, @RequestParam UUID tenantId, @RequestParam UUID userId) {
        deleteUC.delete(tenantId, userId, id);
    }

    @Operation(summary = "Create notification (persist only)")
    @PostMapping
    public NotificationResponseDTO create(@Valid @RequestBody CreateNotificationRequestDTO req) {
        var saved = createHandler.create(req);
        return toDTO(saved);
    }

    // DTOs

    public record NotificationResponseDTO(UUID id, String type, String title, String body,
                                          Map<String, Object> data, boolean read, java.time.Instant createdAt) { }

    public record NotificationListResponseDTO(long totalElements, int totalPages, int page, int size,
                                              java.util.List<NotificationResponseDTO> content) { }

    public record CreateNotificationRequestDTO(@NotNull UUID tenantId, @NotNull UUID userId,
                                               @NotNull String type, @NotNull String title,
                                               @NotNull String body, Map<String, Object> data) { }

    public record MarkReadRequestDTO(@NotNull UUID tenantId, @NotNull UUID userId) { }

    private NotificationResponseDTO toDTO(Notification n) {
        return new NotificationResponseDTO(n.getId(), n.getType(), n.getTitle(), n.getBody(),
                n.getData(), n.isRead(), n.getCreatedAt());
    }

    // Simple in-controller handler for create (could be moved to app layer)
    public static class CreateNotificationHandler {
        private final NotificationRepositoryPort repo;
        public CreateNotificationHandler(NotificationRepositoryPort repo) { this.repo = repo; }
        public Notification create(CreateNotificationRequestDTO req) {
            var notif = new Notification(UUID.randomUUID(), req.tenantId(), req.userId(), req.type(),
                    req.title(), req.body(), req.data(), false, Instant.now());
            repo.save(notif);
            return notif;
        }
    }
}
