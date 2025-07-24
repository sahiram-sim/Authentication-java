package org.example.authentication.utils;

import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class UserLoginToken {

    private final SecretKey secretKey;

    public UserLoginToken(SecretKey secretKey) {
        this.secretKey = secretKey;
    }

    public String generateUserLoginToken(String userToken) {
        long nowMillis = System.currentTimeMillis();
        long expiryMillis = nowMillis + (30 * 60 * 1000); // 30 minutes

        return Jwts.builder()
                .setSubject(userToken)
                .setIssuedAt(new Date(nowMillis))
                .setExpiration(new Date(expiryMillis))
                .signWith(secretKey)
                .compact();
    }
}
