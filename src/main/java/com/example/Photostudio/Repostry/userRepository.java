package com.example.Photostudio.Repostry;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Photostudio.model.Post;
import com.example.Photostudio.model.User;

public interface userRepository extends JpaRepository<User, Long> {
    // no implementation needed
     Optional<User> findByEmail(String email);
}