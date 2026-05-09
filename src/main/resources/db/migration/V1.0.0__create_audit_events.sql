-- V1.0.0__create_audit_events.sql
-- Creates the audit_events table for tracking all authentication events

CREATE TABLE IF NOT EXISTS audit_events
(
    id            UUID                     NOT NULL DEFAULT gen_random_uuid(),
    event_type    VARCHAR(100)             NOT NULL,
    user_id       VARCHAR(255),
    username      VARCHAR(255),
    ip_address    VARCHAR(45),
    user_agent    TEXT,
    timestamp     TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT now(),
    success       BOOLEAN                  NOT NULL DEFAULT true,
    error_message TEXT,
    metadata      JSONB,

    CONSTRAINT pk_audit_events PRIMARY KEY (id)
);

CREATE INDEX IF NOT EXISTS idx_audit_events_user_id
    ON audit_events (user_id);

CREATE INDEX IF NOT EXISTS idx_audit_events_event_type
    ON audit_events (event_type);

CREATE INDEX IF NOT EXISTS idx_audit_events_timestamp
    ON audit_events (timestamp DESC);

COMMENT ON TABLE audit_events IS 'Stores all authentication and user management audit events';
COMMENT ON COLUMN audit_events.event_type IS 'Type of event: LOGIN_SUCCESS, LOGIN_FAILURE, USER_CREATED, etc.';
COMMENT ON COLUMN audit_events.user_id IS 'Keycloak subject (sub claim)';
COMMENT ON COLUMN audit_events.metadata IS 'Additional event-specific data in JSONB format';
