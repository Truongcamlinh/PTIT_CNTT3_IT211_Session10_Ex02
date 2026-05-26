package com.ex02.service;


import com.ex02.dto.CreateUserRequest;
import com.ex02.entity.User;
import com.ex02.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {

    private final UserRepository userRepository;

    public User createUser(CreateUserRequest request) {
        log.info("Creating user: username={}, email={}", request.getUsername(), request.getEmail());

        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .build();

        User savedUser = userRepository.save(user);

        log.info("Create user success: userId={}", savedUser.getId());

        return savedUser;
    }
}