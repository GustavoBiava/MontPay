package com.montpay.api.User.DTO;

import com.montpay.api.User.Enums.UserType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.br.CPF;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record UserFilterDTO(
        @Schema(
                description = "ID of user",
                example = "7c78b4d9-75e8-4031-a264-842fc0f8f058"
        )
        @org.hibernate.validator.constraints.UUID(message = "Id must be valid.")
        UUID id,

        @Schema(
                description = "Name of user",
                example = "Gustavo"
        )
        @Size(min = 2, max = 100, message = "Name invalid size. (Min: 2, Max: 100)")
        String name,

        @Schema(
                description = "Surname of user",
                example = "Biava"
        )
        @Size(min = 2, max = 150, message = "Surname invalid size. (Min: 2, Max: 150)")
        String surname,

        @Schema(
                description = "Unique username of user",
                example = "GustavoBiava"
        )
        @Size(min = 2, max = 55, message = "Username invalid size. (Min: 2, Max: 55)")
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
        @CPF(message = "CPF must be valid.")
        @Size(min = 11, max = 11, message = "CPF invalid size. (Min: 11, Max: 11)")
        String cpf,

        @Schema(
                description = "Email of user",
                example = "gustavobiava@email.com"
        )
        @Email(message = "Email must be valid.")
        String email,

        @Schema(
                description = "Birthday date of user (format: ISO 86001)",
                example = "1996-01-01"
        )
        @Past(message = "Birthday Date must be in the past.")
        LocalDate birthdayDate,

        @Schema(
                description = "Whether the user is active.",
                example = "true"
        )
        Boolean isActive
) {
}
