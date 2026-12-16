package com.montpay.api.User;

import com.montpay.api.User.DTO.CreateUserDTO;
import com.montpay.api.User.DTO.UserResponseDTO;
import com.montpay.api.User.Exceptions.UniqueKeyAlreadyExistsException;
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

        userRepository.findByCpf(user.getCpf())
                .orElseThrow(() -> new UniqueKeyAlreadyExistsException("CPF already registered."));

        userRepository.findByEmail(user.getEmail())
                .orElseThrow(() -> new UniqueKeyAlreadyExistsException("Email already registered."));

        userRepository.findByUsername(user.getUsername())
                .orElseThrow(() -> new UniqueKeyAlreadyExistsException("Username already registered."));

        var newUser = userRepository.save(user);
        return userMapper.toResponseDTO(newUser);
    }
}
