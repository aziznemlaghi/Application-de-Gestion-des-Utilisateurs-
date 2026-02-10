package com.app.projet2.controller;

import com.app.projet2.config.JwtUtil;
import com.app.projet2.dto.LoginRequestDTO;
import com.app.projet2.dto.LoginResponseDTO;
import com.app.projet2.service.CustomUserDetailsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {
    
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final CustomUserDetailsService userDetailsService;
    
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginRequestDTO loginRequest) {
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                loginRequest.getLogin(), 
                loginRequest.getPassword()
            )
        );
        
        final UserDetails userDetails = userDetailsService.loadUserByUsername(loginRequest.getLogin());
        final String token = jwtUtil.generateToken(userDetails);
        
        LoginResponseDTO loginResponse = userDetailsService.getLoginResponse(loginRequest.getLogin());
        loginResponse.setToken(token);
        
        return ResponseEntity.ok(loginResponse);
    }
}