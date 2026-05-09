package com.company.auth.features.audit.infrastructure.persistence.repository;

import com.company.auth.features.audit.domain.entity.AuditEvent;
import com.company.auth.features.audit.domain.entity.AuditEventType;
import com.company.auth.features.audit.domain.repository.AuditEventRepository;
import com.company.auth.features.audit.infrastructure.persistence.mapper.AuditEventMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.OffsetDateTime;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class AuditEventRepositoryImpl implements AuditEventRepository {

    private final AuditEventJpaRepository jpaRepository;
    private final AuditEventMapper mapper;

    @Override
    public void save(AuditEvent event) {
        jpaRepository.save(mapper.toJpaEntity(event));
    }

    @Override
    public List<AuditEvent> findByUserId(String userId) {
        return jpaRepository.findByUserId(userId)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public List<AuditEvent> findByEventType(AuditEventType eventType) {
        return jpaRepository.findByEventType(eventType.name())
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public List<AuditEvent> findByTimestampBetween(OffsetDateTime from, OffsetDateTime to) {
        return jpaRepository.findByTimestampBetween(from, to)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }
}
