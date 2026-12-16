package com.montpay.api.User;

import com.montpay.api.User.DTO.CreateUserDTO;
import com.montpay.api.User.DTO.UserResponseDTO;
import com.montpay.api.User.Enums.UserType;
import org.springframework.stereotype.Component;

import java.util.List;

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

    public UserResponseDTO toResponseDTO(User user) {
        return new UserResponseDTO(
                user.getId(),
                user.getName(),
                user.getSurname(),
                user.getUsername(),
                user.getType(),
                user.getCpf(),
                user.getEmail(),
                user.getPhoneNumber(),
                user.getBirthdayDate(),
                user.getActive(),
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }
}
