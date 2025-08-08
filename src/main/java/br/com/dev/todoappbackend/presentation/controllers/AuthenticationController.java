package br.com.dev.todoappbackend.presentation.controllers;

import br.com.dev.todoappbackend.core.application.dto.AuthRequestDto;
import br.com.dev.todoappbackend.core.application.dto.AuthenticationResponse;
import br.com.dev.todoappbackend.core.application.dto.RefreshTokenDto;
import br.com.dev.todoappbackend.core.application.services.impl.AuthenticationService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {
    private final AuthenticationService authService;

    public AuthenticationController(AuthenticationService authService) {
        this.authService = authService;
    }

    @PostMapping("/signup")
    public ResponseEntity<AuthenticationResponse> register(
            @RequestBody AuthRequestDto request
    ) {
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/signin")
    public ResponseEntity<AuthenticationResponse> login(
            @RequestBody AuthRequestDto request
    ) {
        return ResponseEntity.ok(authService.authenticate(request));
    }

    @PostMapping("/refresh_token")
    public ResponseEntity refreshToken(
            @RequestBody RefreshTokenDto dto,
            HttpServletRequest request,
            HttpServletResponse response
    ) {
        return authService.refreshToken(dto, request, response);
    }
}
