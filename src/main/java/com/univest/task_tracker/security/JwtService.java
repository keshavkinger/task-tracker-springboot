package com.univest.task_tracker.security;

import java.util.Date;

import javax.crypto.SecretKey;//we will need to verify our token

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    private final SecretKey secretKey =
            Keys.hmacShaKeyFor(
                    "my-super-secret-key-for-task-tracker-123456789".getBytes()
            );////////this converts string into bytes and then it convert it into a secretkey

    public String generateToken(String username) {

        return Jwts.builder()//build token
                .subject(username)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
                .signWith(secretKey)
                .compact();
    }
    public String extractUsername(String token) {//parsetoken
    return Jwts.parser()
            .verifyWith(secretKey)
            .build()
            .parseSignedClaims(token)
            .getPayload()
            .getSubject();
}

public boolean isTokenValid(String token, UserDetails userDetails) {
    String username = extractUsername(token);

    return username.equals(userDetails.getUsername());
}//this confirms that the token is valid as we check the name from user
}