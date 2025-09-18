package com.example.adapter.out;

import com.example.adapter.out.repository.UserRepository;
import com.example.application.core.domain.User;
import com.example.application.core.port.out.CreateUserPortOut;
import com.example.shared.mapper.UserMapper;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@ApplicationScoped
@RequiredArgsConstructor
public class CreateUserAdapterOut implements CreateUserPortOut {

    private final UserRepository repository;
    private final UserMapper mapper;

    @Override
    @Transactional
    public User create(User user) {
        log.info("Creating user: {}", user);
        var userEntity = mapper.toEntity(user);
        repository.persist(userEntity);
        user = mapper.toDomain(userEntity);
        log.info("Created user: {}", userEntity);
        return user;
    }

}