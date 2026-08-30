package com.practicas.app.infrastructure.adapter.in.rest.dto.response;
import java.time.LocalDateTime;

public record ErrorResponses(
        LocalDateTime timestamp,
        int status,
        String error,
        String message,
        String path
) {}
