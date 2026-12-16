package com.montpay.api.Exception.DTO;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

public record ErrorResponseDTO(
        @Schema(
                description = "Timestamp of error.",
                example = "2026-12-16T20:55:00Z"
        )
        LocalDateTime timestamp,

        @Schema(
                description = "Status code of error",
                example = "409"
        )
        Integer statusCode,

        @Schema(
                description = "Error message of error",
                example = "Conlict"
        )
        String error,

        @Schema(
                description = "API message of error",
                example = "Username already registered."
        )
        String message,

        @Schema(
                description = "API URI of error",
                example = "/api/v1/users"
        )
        String path
) {
}
