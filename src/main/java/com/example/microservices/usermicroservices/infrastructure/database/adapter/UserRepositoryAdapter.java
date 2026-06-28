package com.example.microservices.usermicroservices.infrastructure.database.adapter;

import com.example.microservices.usermicroservices.domain.model.User;
import com.example.microservices.usermicroservices.domain.repository.UserRepository;
import com.example.microservices.usermicroservices.infrastructure.database.entities.UserEntity;
import com.example.microservices.usermicroservices.infrastructure.database.repository.SpringDataUserRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Component
public class UserRepositoryAdapter implements UserRepository {

    private final SpringDataUserRepository userRepository;

    public UserRepositoryAdapter(SpringDataUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public User save(User user) {
        UserEntity userToSave = UserEntity.builder().
                username(user.getUsername()).
                password(user.getPassword()).
                email(user.getEmail()).
                fullname(user.getFullName()).
                build();

        UserEntity savedUser = userRepository.save(userToSave);

        return new User(
                savedUser.getUsername(),
                savedUser.getPassword(),
                savedUser.getEmail(),
                savedUser.getFullname());
    }

    @Override
    public Optional<User> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return Optional.empty();
    }

    @Override
    public List<User> findAll() {
        return List.of();
    }

    @Override
    public void deleteById(Long id) {

    }
}
