package com.fsad.skill14.controller;

import java.util.Map;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.fsad.skill14.entity.User;
import com.fsad.skill14.repository.UserRepository;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/auth")
public class AuthController {

	private final UserRepository userRepository;

	public AuthController(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	@PostMapping("/register")
	public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
		if (isBlank(request.name()) || isBlank(request.email()) || isBlank(request.password())) {
			return ResponseEntity.badRequest().body(Map.of("message", "All fields are required."));
		}

		String email = request.email().trim().toLowerCase();
		Optional<User> existingUser = userRepository.findByEmail(email);
		if (existingUser.isPresent()) {
			return ResponseEntity.status(HttpStatus.CONFLICT)
				.body(Map.of("message", "Email already registered."));
		}

		User savedUser = userRepository.save(new User(request.name().trim(), email, request.password().trim()));
		return ResponseEntity.status(HttpStatus.CREATED)
			.body(Map.of(
				"message", "Registration successful.",
				"user", toUserResponse(savedUser)
			));
	}

	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginRequest request) {
		if (isBlank(request.email()) || isBlank(request.password())) {
			return ResponseEntity.badRequest().body(Map.of("message", "Email and password are required."));
		}

		String email = request.email().trim().toLowerCase();
		Optional<User> userOptional = userRepository.findByEmail(email);
		if (userOptional.isEmpty() || !userOptional.get().getPassword().equals(request.password().trim())) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
				.body(Map.of("message", "Invalid email or password."));
		}

		return ResponseEntity.ok(toUserResponse(userOptional.get()));
	}

	@GetMapping("/profile/{email}")
	public UserResponse profile(@PathVariable String email) {
		User user = userRepository.findByEmail(email.trim().toLowerCase())
			.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found."));

		return toUserResponse(user);
	}

	private UserResponse toUserResponse(User user) {
		return new UserResponse(user.getId(), user.getName(), user.getEmail());
	}

	private boolean isBlank(String value) {
		return value == null || value.trim().isEmpty();
	}

	public record RegisterRequest(String name, String email, String password) {
	}

	public record LoginRequest(String email, String password) {
	}

	public record UserResponse(Long id, String name, String email) {
	}
}
