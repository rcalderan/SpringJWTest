package com.rcalderan.JWTest.domain.controllers;


import com.rcalderan.JWTest.domain.authentication.TokenService;
import com.rcalderan.JWTest.domain.model.LoginDTO;
import com.rcalderan.JWTest.domain.user.User;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RestController
public class LoginController {

    private final AuthenticationManager authenticationManager;

    private final TokenService tokenService;


    public LoginController(AuthenticationManager authenticationManager, TokenService tokenService) {
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@Valid @RequestBody LoginDTO dto){
        try {
            var authenticationToken = new UsernamePasswordAuthenticationToken(dto.email(), dto.password());

            var authentication =  authenticationManager.authenticate(authenticationToken);

            String token = tokenService.generate((User) Objects.requireNonNull(authentication.getPrincipal()));
            return ResponseEntity.ok(token);

        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }


}
