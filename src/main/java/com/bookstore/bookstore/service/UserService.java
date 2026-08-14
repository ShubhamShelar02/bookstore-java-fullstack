package com.bookstore.bookstore.service;

import com.bookstore.bookstore.model.User;
import com.bookstore.bookstore.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public boolean emailExits(String email){
        return userRepository.findByEmail(email).isPresent();
    }

    public User registerUser(User user){
        return userRepository.save(user);
    }
}
