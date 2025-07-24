package org.example.authentication.controller;

import java.util.Optional;

import org.example.authentication.Reposatory.UserReposatory;
import org.example.authentication.model.User;
import org.example.authentication.utils.AuthResponse;
import org.example.authentication.utils.JwtValidator;
import org.example.authentication.utils.LoginRequest;
// import org.example.authentication.utils.TokenRequest;
import org.example.authentication.utils.UserLoginToken;
import org.example.authentication.utils.Usertoken;
import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserReposatory userRepository;

    @Autowired
    private UserLoginToken userLoginToken;

    @Autowired
    private JwtValidator jwtValidator;

    @PostMapping("/signup")
    public AuthResponse signup(@RequestBody User userData) {
        Optional<User> existingUser = userRepository.findByEmail(userData.getEmail());

        if (existingUser.isPresent()) {
            return new AuthResponse("User already exists with this email!", null);
        }

        // Generating userToken and loginToken
        String generatedUserToken = Usertoken.generateUserToken(userData.getEmail());
        userData.setUserToken(generatedUserToken);
        userRepository.save(userData);

        String loginToken = userLoginToken.generateUserLoginToken(generatedUserToken);

        // Returning response with message and loginToken
        return new AuthResponse("Account Created Successfully!", loginToken);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest loginRequest) {
        Optional<User> userOptional = userRepository.findByEmail(loginRequest.getEmail());

        if (userOptional.isEmpty()) {
            return new AuthResponse("Invalid email or password", null);
        }

        User user = userOptional.get();

        // You should hash and compare passwords in real applications
        if (!user.getPassword().equals(loginRequest.getPassword())) {
            return new AuthResponse("Invalid email or password!", null);
        }
        // Generate JWT using stored userToken
        String loginToken = userLoginToken.generateUserLoginToken(user.getUserToken());

        return new AuthResponse("Login successful", loginToken);
    }

    @GetMapping("/validate")
    public String validateToken(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");

        if (jwtValidator.isTokenValid(token)) {
            String userToken = jwtValidator.extractSubject(token);
            return "Token valid for userToken: " + userToken;
        } else {
            return "Invalid or expired token.";
        }
    }

    // @GetMapping("/profile")
    // public ResponseEntity<?> getUserProfile(@RequestHeader("Authorization") String authHeader) {
    //     String jwt = authHeader.replace("Bearer ", "");

    //     // Validate the token
    //     if (!jwtValidator.isTokenValid(jwt)) {
    //         return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid or expired token.");
    //     }

    //     // Extract userToken (subject from JWT)
    //     String userToken = jwtValidator.extractSubject(jwt);

    //     // Find user using userToken
    //     Optional<User> user = userRepository.findByUserToken(userToken);
    //     System.out.println("Token: " + jwt + " → userToken: " + userToken + " → user: " + user);

    //     if (user.isPresent()) {
    //         return ResponseEntity.ok(user.get());
    //     } else {
    //         return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
    //     }
    // }

}
