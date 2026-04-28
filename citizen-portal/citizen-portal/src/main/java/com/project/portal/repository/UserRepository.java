package com.project.portal.repository;

import com.project.portal.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // 🔥 login
    Optional<User> findByEmail(String email);

    // 🔥 check duplicate email
    boolean existsByEmail(String email);
}