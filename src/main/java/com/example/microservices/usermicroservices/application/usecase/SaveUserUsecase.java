package com.example.microservices.usermicroservices.application.usecase;

import com.example.microservices.usermicroservices.application.dto.SaveUserCommand;
import com.example.microservices.usermicroservices.domain.model.User;
import com.example.microservices.usermicroservices.domain.repository.UserRepository;

public class SaveUserUsecase {
    private final UserRepository userRepository;

    public SaveUserUsecase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User execute(SaveUserCommand user) {
        User userToSave  = new User(
            user.getUsername(),
            user.getPassword(),
            user.getEmail(),
            user.getFullName());

        return userRepository.save(userToSave);
    }
}
