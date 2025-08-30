package com.portfolio.api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ExperienceRequestDto {
    
    @NotBlank(message = "Title is required")
    @Size(max = 100, message = "Title must not exceed 100 characters")
    private String title;
    
    @NotBlank(message = "Company is required")
    @Size(max = 100, message = "Company name must not exceed 100 characters")
    private String company;
    
    @Pattern(regexp = "^(https?|ftp)://[^\\s/$.?#].[^\\s]*$", message = "Company URL must be valid", 
             flags = Pattern.Flag.CASE_INSENSITIVE)
    private String companyUrl;
    
    @NotNull(message = "Start date is required")
    @PastOrPresent(message = "Start date cannot be in the future")
    private LocalDate startDate;
    
    private LocalDate endDate;
    
    @Size(max = 2000, message = "Description must not exceed 2000 characters")
    private String description;
    
    private Boolean isCurrent = false;
    
    private Integer displayOrder;
}
