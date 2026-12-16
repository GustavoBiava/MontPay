package com.montpay.api.Exception.DTO;

import io.swagger.v3.oas.annotations.media.Schema;

public record FieldErrorDTO(
        @Schema(
                description = "Field name.",
                example = "username"
        )
        String field,

        @Schema(
                description = "Error message.",
                example = "Invalid size."
        )
        String message
) {
}
