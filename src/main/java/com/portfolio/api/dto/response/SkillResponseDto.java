package com.portfolio.api.dto.response;

import com.portfolio.api.entity.Skill;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SkillResponseDto {
    private Long id;
    private String name;
    private Skill.SkillCategory category;
    private Integer proficiencyLevel;
    private String iconUrl;
    private Integer displayOrder;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
