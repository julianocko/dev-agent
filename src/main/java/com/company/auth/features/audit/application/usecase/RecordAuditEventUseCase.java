package com.company.auth.features.audit.application.usecase;

import com.company.auth.features.audit.domain.entity.AuditEvent;
import com.company.auth.features.audit.domain.repository.AuditEventRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class RecordAuditEventUseCase {

    private final AuditEventRepository auditEventRepository;

    public void execute(AuditEvent event) {
        try {
            MDC.put("event", event.getEventType().name());
            MDC.put("userId", event.getUserId() != null ? event.getUserId() : "anonymous");

            auditEventRepository.save(event);

            log.info("Audit event recorded: type={} userId={} success={}",
                    event.getEventType(),
                    event.getUserId(),
                    event.isSuccess());
        } catch (Exception ex) {
            log.error("Failed to persist audit event: type={} error={}",
                    event.getEventType(), ex.getMessage(), ex);
        } finally {
            MDC.remove("event");
        }
    }
}
