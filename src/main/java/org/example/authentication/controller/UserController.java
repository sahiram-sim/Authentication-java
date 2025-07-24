package org.example.authentication.controller;

import java.util.Optional;

import org.example.authentication.Reposatory.UserReposatory;
import org.example.authentication.model.User;
import org.example.authentication.utils.JwtValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserReposatory userRepository;
    @Autowired
    private JwtValidator jwtValidator;

    @GetMapping("/profile")
    public ResponseEntity<?> getUserProfile(@RequestHeader("Authorization") String authHeader) {
        String jwt = authHeader.replace("Bearer ", "");

        // Validate the token
        if (!jwtValidator.isTokenValid(jwt)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid or expired token.");
        }

        // Extract userToken (subject from JWT)
        String userToken = jwtValidator.extractSubject(jwt);

        // Find user using userToken
        Optional<User> user = userRepository.findByUserToken(userToken);
        System.out.println("Token: " + jwt + " → userToken: " + userToken + " → user: " + user);

        if (user.isPresent()) {
            return ResponseEntity.ok(user.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }
    }
}
