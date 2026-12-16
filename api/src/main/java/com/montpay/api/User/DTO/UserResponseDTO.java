package com.montpay.api.User.DTO;

import com.montpay.api.User.Enums.UserType;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record UserResponseDTO(
        @Schema(
                description = "ID of user",
                example = "7c78b4d9-75e8-4031-a264-842fc0f8f058"
        )
        UUID id,

        @Schema(
                description = "Name of user",
                example = "Gustavo"
        )
        String name,

        @Schema(
                description = "Surname of user",
                example = "Biava"
        )
        String surname,

        @Schema(
                description = "Unique username of user",
                example = "GustavoBiava"
        )
        String username,

        @Schema(
                description = "Type of user",
                example = "USER"
        )
        UserType type,

        @Schema(
                description = "CPF of user",
                example = "96606262070"
        )
        String cpf,

        @Schema(
                description = "Email of user",
                example = "gustavobiava@email.com"
        )
        String email,

        @Schema(
                description = "Phone number of user",
                example = "48998672300"
        )
        String phoneNumber,

        @Schema(
                description = "Birthday date of user (format: ISO 86001)",
                example = "1996-01-01"
        )
        LocalDate birthdayDate,

        @Schema(
                description = "Whether the user is active.",
                example = "true"
        )
        Boolean isActive,

        @Schema(
                description = "When user is created",
                example = "2026-12-16T18:59:00.000Z"
        )
        LocalDateTime createdAt,

        @Schema(
                description = "Last user update",
                example = "2026-12-16T18:59:00.000Z"
        )
        LocalDateTime updatedAt
) {
}
