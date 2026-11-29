package com.driveease.userservice.controller;

import com.driveease.userservice.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private JwtUtil jwtUtil;

    // In-memory store for demonstration
    private final Map<String, Map<String, Object>> users = new HashMap<>();

    public UserController() {
        // Pre-seed demo Owner
        Map<String, Object> owner = new HashMap<>();
        owner.put("id", "u-1002");
        owner.put("email", "owner12@gmail.com");
        owner.put("password", "123456");
        owner.put("role", "OWNER");
        owner.put("name", "Owner");
        users.put("owner12@gmail.com", owner);

        // Pre-seed demo Customer
        Map<String, Object> customer = new HashMap<>();
        customer.put("id", "u-1003");
        customer.put("email", "customer@driveease.com");
        customer.put("password", "password123");
        customer.put("role", "CUSTOMER");
        customer.put("name", "Customer");
        users.put("customer@driveease.com", customer);
    }

    @GetMapping({"/health", "/actuator/health", "/"})
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> resp = new HashMap<>();
        resp.put("service", "user-service");
        resp.put("status", "UP");
        resp.put("port", 8081);
        return ResponseEntity.ok(resp);
    }

    // Register Endpoint: Supports /api/users/register and /api/v1/users/register
    @PostMapping({"/api/users/register", "/api/v1/users/register", "/api/customer/register", "/api/v1/users/customer/register", "/api/owner/register", "/api/v1/users/owner/register"})
    public ResponseEntity<Map<String, Object>> register(@RequestBody Map<String, Object> body) {
        String email = (String) body.get("email");
        String password = (String) body.get("password");
        String name = (String) body.getOrDefault("name", body.getOrDefault("firstName", "User"));
        String role = (String) body.getOrDefault("role", "CUSTOMER");

        if (email == null || email.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            Map<String, Object> err = new HashMap<>();
            err.put("status", 400);
            err.put("message", "Email and password are required.");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
        }

        String cleanEmail = email.toLowerCase().trim();
        String userId = "u-" + (1000 + users.size() + 1);

        Map<String, Object> newUser = new HashMap<>(body);
        newUser.put("id", userId);
        newUser.put("email", cleanEmail);
        newUser.put("role", role);
        newUser.put("name", name);
        users.put(cleanEmail, newUser);

        // Generate JWT Token
        String token = jwtUtil.generateToken(userId, cleanEmail, role, name);

        Map<String, Object> resp = new HashMap<>();
        resp.put("status", "success");
        resp.put("message", "User registered successfully");
        resp.put("tokenType", "Bearer");
        resp.put("token", token);
        resp.put("accessToken", token);
        resp.put("user", newUser);

        return ResponseEntity.status(HttpStatus.CREATED).body(resp);
    }

    // Login Endpoint: Supports /api/users/login and /api/v1/users/login
    @PostMapping({"/api/users/login", "/api/v1/users/login", "/api/customer/login", "/api/v1/users/customer/login", "/api/owner/login", "/api/v1/users/owner/login"})
    public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, String> creds) {
        String email = creds.get("email");
        String password = creds.get("password");

        if (email == null || password == null) {
            Map<String, Object> err = new HashMap<>();
            err.put("status", 400);
            err.put("message", "Email and password are required.");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
        }

        String cleanEmail = email.toLowerCase().trim();
        Map<String, Object> user = users.get(cleanEmail);

        if (user == null || !password.equals(user.get("password"))) {
            Map<String, Object> err = new HashMap<>();
            err.put("status", 401);
            err.put("message", "Invalid email or password.");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(err);
        }

        String userId = (String) user.get("id");
        String role = (String) user.get("role");
        String name = (String) user.get("name");

        // Generate real JWT token
        String token = jwtUtil.generateToken(userId, cleanEmail, role, name);

        Map<String, Object> resp = new HashMap<>();
        resp.put("status", "success");
        resp.put("tokenType", "Bearer");
        resp.put("token", token);
        resp.put("accessToken", token);
        resp.put("expiresIn", 86400);
        resp.put("user", user);

        return ResponseEntity.ok(resp);
    }
}
