package com.company.auth.features.audit.infrastructure.persistence.repository;

import com.company.auth.features.audit.infrastructure.persistence.entity.AuditEventJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

public interface AuditEventJpaRepository extends JpaRepository<AuditEventJpaEntity, UUID> {

    List<AuditEventJpaEntity> findByUserId(String userId);

    List<AuditEventJpaEntity> findByEventType(String eventType);

    List<AuditEventJpaEntity> findByTimestampBetween(OffsetDateTime from, OffsetDateTime to);
}
