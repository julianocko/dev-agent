package com.company.auth.features.audit.domain.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum AuditEventError {

    AUDIT_PERSISTENCE_FAILED(
            "AUDIT_001",
            "Failed to persist audit event",
            HttpStatus.INTERNAL_SERVER_ERROR
    ),
    AUDIT_EVENT_NOT_FOUND(
            "AUDIT_002",
            "Audit event not found",
            HttpStatus.NOT_FOUND
    );

    private final String code;
    private final String message;
    private final HttpStatus status;
}
