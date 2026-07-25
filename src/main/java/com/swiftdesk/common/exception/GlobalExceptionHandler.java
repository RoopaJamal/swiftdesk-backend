package com.swiftdesk.common.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, Object> handleIllegalArgumentException(
            IllegalArgumentException exception
    ) {
        return Map.of(
                "timestamp", LocalDateTime.now(),
                "status", 409,
                "error", "DUPLICATE_TICKET",
                "message", exception.getMessage()
        );
    }
}