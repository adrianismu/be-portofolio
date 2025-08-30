package com.portfolio.api.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponseDto {
    private String token;
    private String type = "Bearer";
    private String username;
    private String email;
    
    public LoginResponseDto(String token, String username, String email) {
        this.token = token;
        this.username = username;
        this.email = email;
    }
}
