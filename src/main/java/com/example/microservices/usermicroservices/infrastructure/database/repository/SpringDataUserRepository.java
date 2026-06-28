package com.example.microservices.usermicroservices.infrastructure.database.repository;

import com.example.microservices.usermicroservices.infrastructure.database.entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataUserRepository extends JpaRepository<UserEntity, Long> {
}
