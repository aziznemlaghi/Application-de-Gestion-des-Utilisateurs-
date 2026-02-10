package com.app.projet2.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginRequestDTO {
    
    @NotBlank(message = "Le login est obligatoire")
    private String login;
    
    @NotBlank(message = "Le mot de passe est obligatoire")
    private String password;
}