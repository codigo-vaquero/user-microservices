package com.example.microservices.usermicroservices.domain.repository;

import com.example.microservices.usermicroservices.domain.model.User;

import java.util.Optional;
import java.util.List;

public interface UserRepository {

    User save(User user);

    Optional<User> findById(Long id);

    Optional<User> findByEmail(String email);

    List<User> findAll();

    void deleteById(Long id);
}

