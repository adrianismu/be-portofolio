package com.portfolio.api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.util.List;

@Data
public class ProjectRequestDto {
    
    @NotBlank(message = "Title is required")
    @Size(max = 100, message = "Title must not exceed 100 characters")
    private String title;
    
    @Size(max = 2000, message = "Description must not exceed 2000 characters")
    private String description;
    
    @Pattern(regexp = "^(https?|ftp)://[^\\s/$.?#].[^\\s]*$", message = "Image URL must be valid", 
             flags = Pattern.Flag.CASE_INSENSITIVE)
    private String imageUrl;
    
    @Pattern(regexp = "^(https?|ftp)://[^\\s/$.?#].[^\\s]*$", message = "Repository URL must be valid", 
             flags = Pattern.Flag.CASE_INSENSITIVE)
    private String repoUrl;
    
    @Pattern(regexp = "^(https?|ftp)://[^\\s/$.?#].[^\\s]*$", message = "Demo URL must be valid", 
             flags = Pattern.Flag.CASE_INSENSITIVE)
    private String demoUrl;
    
    private List<String> technologies;
    
    private Boolean isFeatured = false;
    
    private Integer displayOrder;
}
