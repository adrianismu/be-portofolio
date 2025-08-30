package com.portfolio.api.dto.response;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class ExperienceResponseDto {
    private Long id;
    private String title;
    private String company;
    private String companyUrl;
    private LocalDate startDate;
    private LocalDate endDate;
    private String description;
    private Boolean isCurrent;
    private Integer displayOrder;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
