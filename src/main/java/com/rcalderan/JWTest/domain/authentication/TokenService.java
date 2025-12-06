package com.rcalderan.JWTest.domain.authentication;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.rcalderan.JWTest.domain.user.User;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class TokenService {
    public String generate(User user){
        try{
            var secret = "12345678";
            var algorithm = Algorithm.HMAC256(secret);
            return JWT.create()
                    .withIssuer("JWT Test")
                    .withSubject(user.getEmail())
                    .withExpiresAt(expiration(3L))
                    .sign(algorithm);

        } catch (JWTVerificationException e) {
            throw new RuntimeException(e);
        }
    }
    private Instant expiration(Long minutes){
        return LocalDateTime.now().plusMinutes(minutes).toInstant(ZoneOffset.of("-3:00"));
    }
}
