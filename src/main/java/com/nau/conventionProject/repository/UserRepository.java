package com.nau.conventionProject.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nau.conventionProject.models.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByName(String name);
}
