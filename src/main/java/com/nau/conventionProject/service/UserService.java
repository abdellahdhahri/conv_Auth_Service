package com.nau.conventionProject.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.nau.conventionProject.models.User;
import com.nau.conventionProject.repository.UserRepository;

@Service
public class UserService {

   @Autowired private UserRepository userRepository;
   @Autowired private PasswordEncoder passwordEncoder;

   public User save(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public Optional<User> findByName(String name){
        return userRepository.findByName(name);
    }
}