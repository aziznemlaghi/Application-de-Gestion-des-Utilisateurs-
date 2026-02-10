package com.app.projet2.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponseDTO {
    private String token;
    private String login;
    private String nom;
    private String prenom;
    private String email;
}