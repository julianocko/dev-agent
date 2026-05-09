package com.company.auth.features.audit.domain;

import com.company.auth.features.audit.domain.entity.AuditEvent;
import com.company.auth.features.audit.domain.entity.AuditEventType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("AuditEvent Domain Entity")
class AuditEventTest {

    @Test
    @DisplayName("should create a success event with all required fields")
    void shouldCreateSuccessEvent() {
        AuditEvent event = AuditEvent.success(
                AuditEventType.LOGIN_SUCCESS,
                "user-123",
                "john@example.com",
                "192.168.1.1",
                "Mozilla/5.0"
        );

        assertThat(event.getId()).isNotNull();
        assertThat(event.getEventType()).isEqualTo(AuditEventType.LOGIN_SUCCESS);
        assertThat(event.getUserId()).isEqualTo("user-123");
        assertThat(event.getUsername()).isEqualTo("john@example.com");
        assertThat(event.getIpAddress()).isEqualTo("192.168.1.1");
        assertThat(event.getUserAgent()).isEqualTo("Mozilla/5.0");
        assertThat(event.getTimestamp()).isNotNull();
        assertThat(event.isSuccess()).isTrue();
        assertThat(event.getErrorMessage()).isNull();
    }

    @Test
    @DisplayName("should create a failure event with error message")
    void shouldCreateFailureEvent() {
        AuditEvent event = AuditEvent.failure(
                AuditEventType.LOGIN_FAILURE,
                null,
                "unknown@example.com",
                "10.0.0.1",
                "curl/7.68.0",
                "Invalid credentials"
        );

        assertThat(event.getId()).isNotNull();
        assertThat(event.getEventType()).isEqualTo(AuditEventType.LOGIN_FAILURE);
        assertThat(event.isSuccess()).isFalse();
        assertThat(event.getErrorMessage()).isEqualTo("Invalid credentials");
        assertThat(event.getUserId()).isNull();
    }

    @Test
    @DisplayName("should create event with metadata")
    void shouldCreateEventWithMetadata() {
        Map<String, Object> metadata = Map.of("clientId", "auth-service", "grantType", "password");

        AuditEvent event = AuditEvent.withMetadata(
                AuditEventType.LOGIN_SUCCESS,
                "user-456",
                "jane@example.com",
                "172.16.0.1",
                "PostmanRuntime/7.32.0",
                metadata
        );

        assertThat(event.getMetadata()).isNotNull();
        assertThat(event.getMetadata()).containsEntry("clientId", "auth-service");
        assertThat(event.getMetadata()).containsEntry("grantType", "password");
        assertThat(event.isSuccess()).isTrue();
    }

    @Test
    @DisplayName("each event should have a unique id")
    void shouldGenerateUniqueIds() {
        AuditEvent first = AuditEvent.success(AuditEventType.LOGOUT, "u1", "u1", "ip", "ua");
        AuditEvent second = AuditEvent.success(AuditEventType.LOGOUT, "u2", "u2", "ip", "ua");

        assertThat(first.getId()).isNotEqualTo(second.getId());
    }
}
