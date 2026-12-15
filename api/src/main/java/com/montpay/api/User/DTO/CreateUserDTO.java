package com.montpay.api.User.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.br.CPF;

import java.time.LocalDate;

public record CreateUserDTO(
        @NotBlank(message = "Name cannot be null or empty.")
        @Size(min = 2, max = 100)
        String name,

        @NotBlank(message = "Surname cannot be null or empty.")
        @Size(min = 2, max = 150)
        String surname,

        @Size(min = 2, max = 55)
        @NotBlank(message = "Username cannot be null or empty.")
        String username,

        @NotBlank(message = "CPF cannot be null or empty.")
        @CPF(message = "CPF must be valid.")
        @Size(min = 11)
        String cpf,

        @NotBlank(message = "Email cannot be null or empty.")
        @Email(message = "Email must be valid.")
        String email,

        @NotBlank(message = "Password cannot be null or empty.")
        String password,

        @NotBlank(message = "Phone Number cannot be null or empty.")
        @Size(min = 11)
        String phoneNumber,

        @NotBlank(message = "Birthday Date cannot be null or empty.")
        @Past(message = "Birthday Date must be in the past.")
        LocalDate birthdayDate
) {
}
