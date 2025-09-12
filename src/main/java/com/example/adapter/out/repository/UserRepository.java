package com.example.adapter.out.repository;

import com.example.adapter.out.repository.entity.UserEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;

@ApplicationScoped
public class UserRepository implements PanacheRepository<UserEntity> {

    public Optional<UserEntity> findByDocument(String document) {
        return find("document", document).firstResultOptional();
    }

}