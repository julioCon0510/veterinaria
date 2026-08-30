package com.practicas.app.infrastructure.adapter.in.rest.exception;

import com.practicas.app.domain.exceptions.DuplicateResourceException;
import com.practicas.app.infrastructure.adapter.in.rest.dto.response.ErrorResponses;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {
    // 1. Atrapa tus validaciones de negocio (como el correo duplicado)
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponses> handleIllegalArgument(IllegalArgumentException ex, HttpServletRequest request) {
        ErrorResponses error = new ErrorResponses(LocalDateTime.now(), HttpStatus.BAD_REQUEST.value(), "Bad Request", ex.getMessage(), request.getRequestURI());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ErrorResponses> handleDuplicateArgument(DuplicateResourceException ex, HttpServletRequest request) {
        ErrorResponses error = new ErrorResponses(LocalDateTime.now(), HttpStatus.CONFLICT.value(), "Database Conflict", ex.getMessage(), request.getRequestURI());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

}
