package com.company.auth.features.audit.domain.repository;

import com.company.auth.features.audit.domain.entity.AuditEvent;
import com.company.auth.features.audit.domain.entity.AuditEventType;

import java.time.OffsetDateTime;
import java.util.List;

public interface AuditEventRepository {

    void save(AuditEvent event);

    List<AuditEvent> findByUserId(String userId);

    List<AuditEvent> findByEventType(AuditEventType eventType);

    List<AuditEvent> findByTimestampBetween(OffsetDateTime from, OffsetDateTime to);
}
