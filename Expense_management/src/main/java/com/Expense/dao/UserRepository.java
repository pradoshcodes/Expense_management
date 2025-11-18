package com.Expense.dao;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Expense.dto.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
