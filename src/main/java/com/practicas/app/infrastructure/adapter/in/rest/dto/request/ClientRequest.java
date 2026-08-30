package com.practicas.app.infrastructure.adapter.in.rest.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import static com.practicas.app.infrastructure.adapter.in.rest.constant.ValidationMessages.*;

public record ClientRequest(
        Long id,
        @NotBlank(message = CLIENT_NAME_REQUIRED)
        String name,
        @NotBlank(message = CLIENT_PHONE_REQUIRED)
        String phone,
        @NotBlank(message = CLIENT_EMAIL_REQUIRED)
        @Email(message = CLIENT_EMAIL_INVALID)
        String email,
        String address
) {}
