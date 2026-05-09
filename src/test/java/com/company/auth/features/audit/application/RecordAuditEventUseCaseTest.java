package com.company.auth.features.audit.application;

import com.company.auth.features.audit.application.usecase.RecordAuditEventUseCase;
import com.company.auth.features.audit.domain.entity.AuditEvent;
import com.company.auth.features.audit.domain.entity.AuditEventType;
import com.company.auth.features.audit.domain.repository.AuditEventRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("RecordAuditEventUseCase")
class RecordAuditEventUseCaseTest {

    @Mock
    private AuditEventRepository auditEventRepository;

    @InjectMocks
    private RecordAuditEventUseCase useCase;

    @Test
    @DisplayName("should save audit event successfully")
    void shouldSaveAuditEvent() {
        AuditEvent event = AuditEvent.success(
                AuditEventType.LOGIN_SUCCESS,
                "user-123",
                "john@example.com",
                "127.0.0.1",
                "Test/1.0"
        );

        useCase.execute(event);

        verify(auditEventRepository, times(1)).save(event);
    }

    @Test
    @DisplayName("should not throw when repository fails - audit must not break main flow")
    void shouldNotThrowWhenRepositoryFails() {
        AuditEvent event = AuditEvent.success(
                AuditEventType.LOGIN_SUCCESS,
                "user-123",
                "john@example.com",
                "127.0.0.1",
                "Test/1.0"
        );

        doThrow(new RuntimeException("DB unavailable"))
                .when(auditEventRepository).save(any());

        org.junit.jupiter.api.Assertions.assertDoesNotThrow(() -> useCase.execute(event));
    }

    @Test
    @DisplayName("should save failure audit event")
    void shouldSaveFailureEvent() {
        AuditEvent event = AuditEvent.failure(
                AuditEventType.LOGIN_FAILURE,
                null,
                "unknown@example.com",
                "10.0.0.1",
                "Test/1.0",
                "Invalid credentials"
        );

        useCase.execute(event);

        verify(auditEventRepository, times(1)).save(event);
    }
}
