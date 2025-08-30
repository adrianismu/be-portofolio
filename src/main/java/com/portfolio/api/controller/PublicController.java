package com.portfolio.api.controller;

import com.portfolio.api.dto.request.ContactMessageRequestDto;
import com.portfolio.api.dto.response.ApiResponseDto;
import com.portfolio.api.dto.response.ContactMessageResponseDto;
import com.portfolio.api.dto.response.ExperienceResponseDto;
import com.portfolio.api.dto.response.ProjectResponseDto;
import com.portfolio.api.dto.response.SkillResponseDto;
import com.portfolio.api.entity.Skill;
import com.portfolio.api.service.ContactMessageService;
import com.portfolio.api.service.ExperienceService;
import com.portfolio.api.service.ProjectService;
import com.portfolio.api.service.SkillService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/public")
@RequiredArgsConstructor
@Tag(name = "Public API", description = "Public endpoints for portfolio data")
public class PublicController {
    
    private final ProjectService projectService;
    private final ExperienceService experienceService;
    private final SkillService skillService;
    private final ContactMessageService contactMessageService;
    
    // Project endpoints
    @GetMapping("/projects")
    @Operation(summary = "Get all projects", description = "Retrieve all projects ordered by display order")
    public ResponseEntity<ApiResponseDto<List<ProjectResponseDto>>> getAllProjects() {
        List<ProjectResponseDto> projects = projectService.getAllProjects();
        return ResponseEntity.ok(ApiResponseDto.success(projects));
    }
    
    @GetMapping("/projects/featured")
    @Operation(summary = "Get featured projects", description = "Retrieve only featured projects")
    public ResponseEntity<ApiResponseDto<List<ProjectResponseDto>>> getFeaturedProjects() {
        List<ProjectResponseDto> projects = projectService.getFeaturedProjects();
        return ResponseEntity.ok(ApiResponseDto.success(projects));
    }
    
    @GetMapping("/projects/{id}")
    @Operation(summary = "Get project by ID", description = "Retrieve a specific project by its ID")
    public ResponseEntity<ApiResponseDto<ProjectResponseDto>> getProjectById(
            @Parameter(description = "Project ID") @PathVariable Long id) {
        ProjectResponseDto project = projectService.getProjectById(id);
        return ResponseEntity.ok(ApiResponseDto.success(project));
    }
    
    @GetMapping("/projects/search")
    @Operation(summary = "Search projects", description = "Search projects by keyword in title or description")
    public ResponseEntity<ApiResponseDto<List<ProjectResponseDto>>> searchProjects(
            @Parameter(description = "Search keyword") @RequestParam String keyword) {
        List<ProjectResponseDto> projects = projectService.searchProjects(keyword);
        return ResponseEntity.ok(ApiResponseDto.success(projects));
    }
    
    @GetMapping("/projects/technologies")
    @Operation(summary = "Filter projects by technologies", description = "Get projects that use specific technologies")
    public ResponseEntity<ApiResponseDto<List<ProjectResponseDto>>> getProjectsByTechnologies(
            @Parameter(description = "List of technologies") @RequestParam List<String> technologies) {
        List<ProjectResponseDto> projects = projectService.getProjectsByTechnologies(technologies);
        return ResponseEntity.ok(ApiResponseDto.success(projects));
    }
    
    // Experience endpoints
    @GetMapping("/experiences")
    @Operation(summary = "Get all experiences", description = "Retrieve all work experiences ordered by display order")
    public ResponseEntity<ApiResponseDto<List<ExperienceResponseDto>>> getAllExperiences() {
        List<ExperienceResponseDto> experiences = experienceService.getAllExperiences();
        return ResponseEntity.ok(ApiResponseDto.success(experiences));
    }
    
    @GetMapping("/experiences/current")
    @Operation(summary = "Get current experiences", description = "Retrieve current work experiences")
    public ResponseEntity<ApiResponseDto<List<ExperienceResponseDto>>> getCurrentExperiences() {
        List<ExperienceResponseDto> experiences = experienceService.getCurrentExperiences();
        return ResponseEntity.ok(ApiResponseDto.success(experiences));
    }
    
    @GetMapping("/experiences/timeline")
    @Operation(summary = "Get experiences timeline", description = "Retrieve experiences ordered by start date")
    public ResponseEntity<ApiResponseDto<List<ExperienceResponseDto>>> getExperiencesTimeline() {
        List<ExperienceResponseDto> experiences = experienceService.getExperiencesByDate();
        return ResponseEntity.ok(ApiResponseDto.success(experiences));
    }
    
    @GetMapping("/experiences/{id}")
    @Operation(summary = "Get experience by ID", description = "Retrieve a specific experience by its ID")
    public ResponseEntity<ApiResponseDto<ExperienceResponseDto>> getExperienceById(
            @Parameter(description = "Experience ID") @PathVariable Long id) {
        ExperienceResponseDto experience = experienceService.getExperienceById(id);
        return ResponseEntity.ok(ApiResponseDto.success(experience));
    }
    
    // Skill endpoints
    @GetMapping("/skills")
    @Operation(summary = "Get all skills", description = "Retrieve all skills ordered by display order")
    public ResponseEntity<ApiResponseDto<List<SkillResponseDto>>> getAllSkills() {
        List<SkillResponseDto> skills = skillService.getAllSkills();
        return ResponseEntity.ok(ApiResponseDto.success(skills));
    }
    
    @GetMapping("/skills/category/{category}")
    @Operation(summary = "Get skills by category", description = "Retrieve skills filtered by category")
    public ResponseEntity<ApiResponseDto<List<SkillResponseDto>>> getSkillsByCategory(
            @Parameter(description = "Skill category") @PathVariable Skill.SkillCategory category) {
        List<SkillResponseDto> skills = skillService.getSkillsByCategory(category);
        return ResponseEntity.ok(ApiResponseDto.success(skills));
    }
    
    @GetMapping("/skills/{id}")
    @Operation(summary = "Get skill by ID", description = "Retrieve a specific skill by its ID")
    public ResponseEntity<ApiResponseDto<SkillResponseDto>> getSkillById(
            @Parameter(description = "Skill ID") @PathVariable Long id) {
        SkillResponseDto skill = skillService.getSkillById(id);
        return ResponseEntity.ok(ApiResponseDto.success(skill));
    }
    
    // Contact endpoint
    @PostMapping("/contact")
    @Operation(summary = "Send contact message", description = "Submit a contact form message")
    public ResponseEntity<ApiResponseDto<ContactMessageResponseDto>> sendContactMessage(
            @Valid @RequestBody ContactMessageRequestDto requestDto,
            HttpServletRequest request) {
        ContactMessageResponseDto response = contactMessageService.createMessage(requestDto, request);
        return ResponseEntity.ok(ApiResponseDto.success("Message sent successfully", response));
    }
}
