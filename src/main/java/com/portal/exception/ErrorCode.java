package com.portal.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum ErrorCode {
    ENTITY_NOT_FOUND("Portal-404", "The requested entity was not found", HttpStatus.NOT_FOUND),
    INVALID_ARGUMENT("Portal-400", "One or more arguments are invalid", HttpStatus.BAD_REQUEST),
    NAME_ALREADY_EXISTS("Portal-400-1", "This name is already in use", HttpStatus.BAD_REQUEST),
    SYSTEM_ERROR("Portal-500", "An internal system error occurred", HttpStatus.INTERNAL_SERVER_ERROR),
    UNAUTHORIZED("Portal-401", "Unauthorized access", HttpStatus.UNAUTHORIZED);

    private final String code;
    private final String message;
    private final HttpStatus status;

    ErrorCode(String code, String message, HttpStatus status) {
        this.code = code;
        this.message = message;
        this.status = status;
    }
}
