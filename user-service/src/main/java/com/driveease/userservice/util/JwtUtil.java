package com.driveease.userservice.util;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtUtil {

    // 256-bit secret key for HMAC-SHA256
    private static final String SECRET_STRING = "DriveEaseSuperSecretJWTKey2026DriveEaseSuperSecretJWTKey2026!";
    private final Key key = Keys.hmacShaKeyFor(SECRET_STRING.getBytes());

    public String generateToken(String userId, String email, String role, String name) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", userId);
        claims.put("email", email);
        claims.put("role", role);
        claims.put("name", name);

        long nowMillis = System.currentTimeMillis();
        long expMillis = nowMillis + 86400000; // 24 hours in ms

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(email)
                .setIssuedAt(new Date(nowMillis))
                .setExpiration(new Date(expMillis))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }
}
