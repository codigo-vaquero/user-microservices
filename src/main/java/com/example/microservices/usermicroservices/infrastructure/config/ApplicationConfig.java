package com.example.microservices.usermicroservices.infrastructure.config;

import com.example.microservices.usermicroservices.application.usecase.SaveUserUsecase;
import com.example.microservices.usermicroservices.domain.repository.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {

    @Bean
    public SaveUserUsecase saveUserUsecase(UserRepository userRepository) {
        return new SaveUserUsecase(userRepository);
    }
}
