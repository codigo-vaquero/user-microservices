package com.example.microservices.usermicroservices.application.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class SaveUserCommand {

    private String username;
    private String password;
    private String email;
    private String fullName;
}
