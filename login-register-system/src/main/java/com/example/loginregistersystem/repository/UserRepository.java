package com.example.loginregistersystem.repository;

import com.example.loginregistersystem.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // 根据用户名+密码查询
    User findByUsernameAndPassword(String username, String password);
}