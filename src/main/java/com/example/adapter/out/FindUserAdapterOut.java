package com.example.adapter.out;

import com.example.adapter.out.repository.UserRepository;
import com.example.application.core.domain.User;
import com.example.application.core.port.out.FindUserPortOut;
import com.example.common.mapper.UserMapper;
import jakarta.enterprise.context.ApplicationScoped;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.Optional;

@Slf4j
@ApplicationScoped
@RequiredArgsConstructor
public class FindUserAdapterOut implements FindUserPortOut {

    private final UserRepository repository;
    private final UserMapper mapper;

    @Override
    public Optional<User> findByDocument(String document) {
        return repository.findByDocument(document).map(mapper::toDomain);
    }

}