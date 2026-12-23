package com.manucgois.taskmanager.service;

import com.manucgois.taskmanager.domain.entity.User;
import com.manucgois.taskmanager.dto.request.CreateUserRequest;
import com.manucgois.taskmanager.dto.response.UserResponse;
import com.manucgois.taskmanager.exception.BusinessException;
import com.manucgois.taskmanager.exception.ResourceNotFoundException;
import com.manucgois.taskmanager.repository.UserRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    @Transactional
    public UserResponse create(CreateUserRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new BusinessException("Já existe um usuário com este e-mail.");
        }

        User user = new User(request.name(), request.email());
        User savedUser = userRepository.save(user);

        return UserResponse.from(savedUser);

    }

    @Transactional(readOnly = true)
    public List<UserResponse> findAll() {
        return userRepository.findAll()
                .stream()
                .map(UserResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public UserResponse findById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado: " + id));

        return UserResponse.from(user);
    }
}
