package com.company.auth.features.audit.domain.entity;

public enum AuditEventType {

    // User lifecycle
    USER_CREATED,
    PROFILE_UPDATED,
    PROFILE_ACCESSED,

    // Authentication
    LOGIN_SUCCESS,
    LOGIN_FAILURE,
    LOGOUT,

    // Token management
    TOKEN_REFRESHED,
    TOKEN_REFRESH_FAILED,

    // Password
    PASSWORD_RESET_REQUESTED,

    // Administration
    USERS_LISTED
}
