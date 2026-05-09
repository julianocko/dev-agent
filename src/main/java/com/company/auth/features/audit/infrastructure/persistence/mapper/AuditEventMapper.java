package com.company.auth.features.audit.infrastructure.persistence.mapper;

import com.company.auth.features.audit.domain.entity.AuditEvent;
import com.company.auth.features.audit.domain.entity.AuditEventType;
import com.company.auth.features.audit.infrastructure.persistence.entity.AuditEventJpaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AuditEventMapper {

    @Mapping(target = "eventType", expression = "java(domain.getEventType().name())")
    AuditEventJpaEntity toJpaEntity(AuditEvent domain);

    @Mapping(target = "eventType", expression = "java(AuditEventType.valueOf(jpa.getEventType()))")
    AuditEvent toDomain(AuditEventJpaEntity jpa);
}
