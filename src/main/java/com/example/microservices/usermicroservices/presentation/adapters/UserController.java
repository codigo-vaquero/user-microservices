package com.example.microservices.usermicroservices.presentation.adapters;

import com.example.microservices.usermicroservices.application.dto.SaveUserCommand;
import com.example.microservices.usermicroservices.application.usecase.SaveUserUsecase;
import com.example.microservices.usermicroservices.domain.model.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/users")
public class UserController {

    private final SaveUserUsecase saveUserUsecase;

    public UserController(SaveUserUsecase saveUserUsecase) {
        this.saveUserUsecase = saveUserUsecase;
    }

    @PostMapping
    public ResponseEntity<User> saveUser(@RequestBody SaveUserCommand command) {
        User savedUser = saveUserUsecase.execute(command);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedUser);
    }
}
