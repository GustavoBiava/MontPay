package com.montpay.api.User;

import com.montpay.api.User.DTO.CreateUserDTO;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class UserMapper {

    public User toEntity(CreateUserDTO createUserDTO) {
        var user = new User();

        user.setName(createUserDTO.name());
        user.setSurname(createUserDTO.surname());
        user.setUsername(createUserDTO.username());
        user.setType(UserType.USER);
        user.setCpf(createUserDTO.cpf());
        user.setEmail(createUserDTO.email());
        user.setPassword(createUserDTO.password());
        user.setPhoneNumber(createUserDTO.phoneNumber());
        user.setBirthdayDate(createUserDTO.birthdayDate());
        user.setActive(true);

        return user;
    }

}
