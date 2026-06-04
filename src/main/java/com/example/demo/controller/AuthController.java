package com.example.demo.controller;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.LoginResponse;
import com.example.demo.security.JwtService;

import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {

    private final JwtService jwtService;

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {

        if ("admin".equals(request.getUsername()) &&
            "1234".equals(request.getPassword())) {

            String token = jwtService.generarToken(
                    request.getUsername(),
                    "ROLE_ADMIN"
            );

            return new LoginResponse(token);
        }

        if ("user".equals(request.getUsername()) &&
            "1234".equals(request.getPassword())) {

            String token = jwtService.generarToken(
                    request.getUsername(),
                    "ROLE_USER"
            );

            return new LoginResponse(token);
        }

        throw new RuntimeException("Credenciales incorrectas");
    }

    @GetMapping("/username")
    public String username(@RequestParam String token) {

        return jwtService.extraerUsername(token);

    }

}