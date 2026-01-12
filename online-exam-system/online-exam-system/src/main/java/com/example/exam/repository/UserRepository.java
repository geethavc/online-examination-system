package com.example.exam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.exam.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsernameAndPassword(String username, String password);
}
