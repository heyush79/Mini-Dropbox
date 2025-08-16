package com.minidropbox.dropbox.repoLayer;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.minidropbox.dropbox.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
}
