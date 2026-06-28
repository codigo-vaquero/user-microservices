package com.example.microservices.usermicroservices.domain.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class User {

    private Long id;
    private String username;
    private String password;
    private String email;
    private String fullName;

    public User(
        String username,
        String password,
        String email,
        String fullName
    ){
        this.username = username;
        this.password = password;
        this.email = email;
        this.fullName = fullName;
    }
}
