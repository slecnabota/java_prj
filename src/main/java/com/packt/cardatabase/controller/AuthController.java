package com.packt.cardatabase.controller;

import com.packt.cardatabase.dto.AccountCredentials;
import com.packt.cardatabase.dto.LoginResponse;
import com.packt.cardatabase.entity.AppUser;
import com.packt.cardatabase.repository.AppUserRepository;
import com.packt.cardatabase.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final JwtService jwtService;
    private final AuthenticationManager authManager;
    private final AppUserRepository userRepo;
    private final PasswordEncoder encoder;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody AccountCredentials credentials) {

        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        credentials.username(), credentials.password()
                )
        );

        String token = jwtService.generateToken(auth.getName());

        return ResponseEntity.ok()
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .header(HttpHeaders.ACCESS_CONTROL_EXPOSE_HEADERS, "Authorization")
                .body(new LoginResponse(token, auth.getName()));
    }

    @PostMapping("/register")
    public ResponseEntity<LoginResponse> register(@RequestBody AccountCredentials credentials) {

        if (credentials.username() == null || credentials.password() == null ||
                credentials.username().isBlank() || credentials.password().isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        Optional<AppUser> existing = userRepo.findByUsername(credentials.username());
        if (existing.isPresent()) {
            return ResponseEntity.badRequest().build();
        }

        AppUser newUser = AppUser.builder()
                .username(credentials.username())
                .password(encoder.encode(credentials.password()))
                .role("USER")
                .build();

        userRepo.save(newUser);

        String token = jwtService.generateToken(newUser.getUsername());

        return ResponseEntity.ok()
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .header(HttpHeaders.ACCESS_CONTROL_EXPOSE_HEADERS, "Authorization")
                .body(new LoginResponse(token, newUser.getUsername()));
    }
}