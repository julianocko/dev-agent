package com.company.auth.features.audit.domain.entity;

import lombok.Builder;
import lombok.Getter;

import java.time.OffsetDateTime;
import java.util.Map;
import java.util.UUID;

@Getter
@Builder
public class AuditEvent {

    private final UUID id;
    private final AuditEventType eventType;
    private final String userId;
    private final String username;
    private final String ipAddress;
    private final String userAgent;
    private final OffsetDateTime timestamp;
    private final boolean success;
    private final String errorMessage;
    private final Map<String, Object> metadata;

    public static AuditEvent success(
            AuditEventType eventType,
            String userId,
            String username,
            String ipAddress,
            String userAgent
    ) {
        return AuditEvent.builder()
                .id(UUID.randomUUID())
                .eventType(eventType)
                .userId(userId)
                .username(username)
                .ipAddress(ipAddress)
                .userAgent(userAgent)
                .timestamp(OffsetDateTime.now())
                .success(true)
                .build();
    }

    public static AuditEvent failure(
            AuditEventType eventType,
            String userId,
            String username,
            String ipAddress,
            String userAgent,
            String errorMessage
    ) {
        return AuditEvent.builder()
                .id(UUID.randomUUID())
                .eventType(eventType)
                .userId(userId)
                .username(username)
                .ipAddress(ipAddress)
                .userAgent(userAgent)
                .timestamp(OffsetDateTime.now())
                .success(false)
                .errorMessage(errorMessage)
                .build();
    }

    public static AuditEvent withMetadata(
            AuditEventType eventType,
            String userId,
            String username,
            String ipAddress,
            String userAgent,
            Map<String, Object> metadata
    ) {
        return AuditEvent.builder()
                .id(UUID.randomUUID())
                .eventType(eventType)
                .userId(userId)
                .username(username)
                .ipAddress(ipAddress)
                .userAgent(userAgent)
                .timestamp(OffsetDateTime.now())
                .success(true)
                .metadata(metadata)
                .build();
    }
}
