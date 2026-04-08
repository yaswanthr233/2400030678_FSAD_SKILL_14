package com.fsad.skill14.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fsad.skill14.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
	Optional<User> findByEmail(String email);
}
