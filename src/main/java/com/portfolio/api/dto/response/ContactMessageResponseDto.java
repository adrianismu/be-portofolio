package com.portfolio.api.dto.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ContactMessageResponseDto {
    private Long id;
    private String name;
    private String email;
    private String subject;
    private String message;
    private Boolean isRead;
    private String ipAddress;
    private LocalDateTime createdAt;
}
