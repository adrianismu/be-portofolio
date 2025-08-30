package com.portfolio.api.dto.request;

import com.portfolio.api.entity.Skill;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class SkillRequestDto {
    
    @NotBlank(message = "Skill name is required")
    @Size(max = 50, message = "Skill name must not exceed 50 characters")
    private String name;
    
    @NotNull(message = "Category is required")
    private Skill.SkillCategory category;
    
    @Min(value = 1, message = "Proficiency level must be between 1 and 5")
    @Max(value = 5, message = "Proficiency level must be between 1 and 5")
    private Integer proficiencyLevel;
    
    @Pattern(regexp = "^(https?|ftp)://[^\\s/$.?#].[^\\s]*$", message = "Icon URL must be valid", 
             flags = Pattern.Flag.CASE_INSENSITIVE)
    private String iconUrl;
    
    private Integer displayOrder;
}
