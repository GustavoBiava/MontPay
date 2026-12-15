package com.montpay.api.User;

import com.montpay.api.User.DTO.CreateUserDTO;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private UserRepository userRepository;
    private UserMapper userMapper;

    public UserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public User insert(CreateUserDTO createUserDTO) {
        var user = userMapper.toEntity(createUserDTO);

        return userRepository.save(user);
    }
}
