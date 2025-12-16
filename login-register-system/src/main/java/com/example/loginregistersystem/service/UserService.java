package com.example.loginregistersystem.service;

import com.example.loginregistersystem.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;

public interface UserService {
    User findByUsernameAndPassword(String username, String password);
    void saveUser(User user);
    Page<User> getUsersByPage(Pageable pageable);
    Optional<User> getUserById(Long id);
    void deleteUserById(Long id);
}