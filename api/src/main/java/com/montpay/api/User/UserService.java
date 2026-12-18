package com.montpay.api.User;

import com.montpay.api.User.DTO.CreateUserDTO;
import com.montpay.api.User.DTO.UserFilterDTO;
import com.montpay.api.User.DTO.UserResponseDTO;
import com.montpay.api.User.Exceptions.UniqueKeyAlreadyExistsException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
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
                .ifPresent(existingUser -> {
                    throw new UniqueKeyAlreadyExistsException("CPF already registered.");
                });

        userRepository.findByEmail(user.getEmail())
                .ifPresent((existingUser) -> {
                    throw new UniqueKeyAlreadyExistsException("Email already registered.");
                });

        userRepository.findByUsername(user.getUsername())
                .ifPresent((existingUser) -> {
                    throw new UniqueKeyAlreadyExistsException("Username already registered.");
                });

        var newUser = userRepository.save(user);
        return userMapper.toResponseDTO(newUser);
    }

    public Page<UserResponseDTO> findAll(UserFilterDTO userFilterDTO, Pageable pageable) {
        Specification<User> specification = UserSpecification.filter(userFilterDTO);

        Page<User> users = userRepository.findAll(specification, pageable);

        return users.map(userMapper::toResponseDTO);
    }
}
