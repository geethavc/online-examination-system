package com.example.exam.service;

import org.springframework.stereotype.Service;
import com.example.exam.model.User;
import com.example.exam.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public User login(String u, String p) {
        return repo.findByUsernameAndPassword(u, p);
    }
}

