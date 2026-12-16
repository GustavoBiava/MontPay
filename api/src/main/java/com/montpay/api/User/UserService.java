package com.montpay.api.User;

import com.montpay.api.User.DTO.CreateUserDTO;
import com.montpay.api.User.DTO.UserResponseDTO;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private UserRepository userRepository;
    private UserMapper userMapper;

    public UserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public UserResponseDTO insert(CreateUserDTO createUserDTO) {
        var user = userMapper.toEntity(createUserDTO);
        var newUser = userRepository.save(user);

        return userMapper.toResponseDTO(newUser);
    }
}
