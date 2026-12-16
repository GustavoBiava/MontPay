package com.montpay.api.Exception.DTO;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.List;

public record ValidationErrorDTO(
        @Schema(
                description = "Timestamp of error.",
                example = "2026-12-16T20:55:00Z"
        )
        LocalDateTime timestamp,

        @Schema(
                description = "Status code of error",
                example = "400"
        )
        Integer statusCode,

        @Schema(
                description = "Error message of error",
                example = "Bad request"
        )
        String error,

        @Schema(
                description = "API message of error",
                example = "Invalid fields."
        )
        String message,

        @Schema(
                description = "List of validation errors",
                example = "[{\"field\":\"cpf\",\"message\":\"Invalid size.\"}]"
        )
        List<FieldErrorDTO> fields,

        @Schema(
                description = "API URI of error",
                example = "/api/v1/users"
        )
        String path
) {
}

