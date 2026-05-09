package com.company.auth.shared.exception;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.net.URI;
import java.time.OffsetDateTime;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final String REQUEST_ID_ATTR = "requestId";
    private static final String TIMESTAMP_ATTR = "timestamp";

    @ExceptionHandler(AuthServiceException.class)
    public ProblemDetail handleAuthServiceException(AuthServiceException ex, HttpServletRequest request) {
        log.warn("Business exception: code={} message={}", ex.getCode(), ex.getMessage());

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(ex.getStatus(), ex.getMessage());
        problem.setType(URI.create("/errors/" + ex.getCode().toLowerCase()));
        problem.setTitle(ex.getStatus().getReasonPhrase());
        problem.setProperty(REQUEST_ID_ATTR, resolveRequestId(request));
        problem.setProperty(TIMESTAMP_ATTR, OffsetDateTime.now().toString());
        problem.setProperty("code", ex.getCode());
        return problem;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidationException(MethodArgumentNotValidException ex, HttpServletRequest request) {
        Map<String, String> errors = ex.getBindingResult().getFieldErrors().stream()
                .collect(Collectors.toMap(
                        FieldError::getField,
                        fe -> fe.getDefaultMessage() != null ? fe.getDefaultMessage() : "Invalid value",
                        (a, b) -> a
                ));

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.UNPROCESSABLE_ENTITY,
                "Request validation failed"
        );
        problem.setType(URI.create("/errors/validation-failed"));
        problem.setTitle("Validation Failed");
        problem.setProperty(REQUEST_ID_ATTR, resolveRequestId(request));
        problem.setProperty(TIMESTAMP_ATTR, OffsetDateTime.now().toString());
        problem.setProperty("violations", errors);
        return problem;
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ProblemDetail handleAccessDenied(AccessDeniedException ex, HttpServletRequest request) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.FORBIDDEN,
                "You do not have permission to access this resource"
        );
        problem.setType(URI.create("/errors/access-denied"));
        problem.setTitle("Access Denied");
        problem.setProperty(REQUEST_ID_ATTR, resolveRequestId(request));
        problem.setProperty(TIMESTAMP_ATTR, OffsetDateTime.now().toString());
        return problem;
    }

    @ExceptionHandler(AuthenticationException.class)
    public ProblemDetail handleAuthentication(AuthenticationException ex, HttpServletRequest request) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.UNAUTHORIZED,
                "Authentication required"
        );
        problem.setType(URI.create("/errors/unauthorized"));
        problem.setTitle("Unauthorized");
        problem.setProperty(REQUEST_ID_ATTR, resolveRequestId(request));
        problem.setProperty(TIMESTAMP_ATTR, OffsetDateTime.now().toString());
        return problem;
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleGenericException(Exception ex, HttpServletRequest request) {
        log.error("Unhandled exception: {}", ex.getMessage(), ex);

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "An unexpected error occurred"
        );
        problem.setType(URI.create("/errors/internal-error"));
        problem.setTitle("Internal Server Error");
        problem.setProperty(REQUEST_ID_ATTR, resolveRequestId(request));
        problem.setProperty(TIMESTAMP_ATTR, OffsetDateTime.now().toString());
        return problem;
    }

    private String resolveRequestId(HttpServletRequest request) {
        String requestId = request.getHeader("X-Request-ID");
        return requestId != null ? requestId : UUID.randomUUID().toString();
    }
}
