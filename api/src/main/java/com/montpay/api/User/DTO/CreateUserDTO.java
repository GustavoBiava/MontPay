package com.montpay.api.User.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.br.CPF;

import java.time.LocalDate;

public record CreateUserDTO(
        @Schema(
                description = "Name of user",
                example = "Gustavo",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank(message = "Name cannot be null or empty.")
        @Size(min = 2, max = 100, message = "Name invalid size. (Min: 2, Max: 100)")
        String name,

        @Schema(
                description = "Surname of user",
                example = "Biava",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank(message = "Surname cannot be null or empty.")
        @Size(min = 2, max = 150, message = "Surname invalid size. (Min: 2, Max: 150)")
        String surname,

        @Schema(
                description = "Unique username of user",
                example = "GustavoBiava",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @Size(min = 2, max = 55, message = "Username invalid size. (Min: 2, Max: 55)")
        @NotBlank(message = "Username cannot be null or empty.")
        String username,

        @Schema(
                description = "CPF of user",
                example = "96606262070",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank(message = "CPF cannot be null or empty.")
        @CPF(message = "CPF must be valid.")
        @Size(min = 11, max = 11, message = "Cpf invalid size. (Min: 11, Max: 11)")
        String cpf,

        @Schema(
                description = "Email of user",
                example = "gustavobiava@email.com",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank(message = "Email cannot be null or empty.")
        @Email(message = "Email must be valid.")
        String email,

        @Schema(
                description = "Password of user",
                example = "StrongPass67@#",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank(message = "Password cannot be null or empty.")
        String password,

        @Schema(
                description = "Phone number of user",
                example = "48998672300",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank(message = "Phone Number cannot be null or empty.")
        @Size(min = 11, max = 11, message = "Phone Number invalid size. (Min: 11, Max: 11)")
        String phoneNumber,

        @Schema(
                description = "Birthday date of user (format: ISO 86001)",
                example = "1996-01-01",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotNull(message = "Birthday Date cannot be null or empty.")
        @Past(message = "Birthday Date must be in the past.")
        LocalDate birthdayDate
) {
}
