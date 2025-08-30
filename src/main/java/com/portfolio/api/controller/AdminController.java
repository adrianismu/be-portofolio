package com.portfolio.api.controller;

import com.portfolio.api.dto.request.ExperienceRequestDto;
import com.portfolio.api.dto.request.ProjectRequestDto;
import com.portfolio.api.dto.request.SkillRequestDto;
import com.portfolio.api.dto.response.ApiResponseDto;
import com.portfolio.api.dto.response.ContactMessageResponseDto;
import com.portfolio.api.dto.response.ExperienceResponseDto;
import com.portfolio.api.dto.response.ProjectResponseDto;
import com.portfolio.api.dto.response.SkillResponseDto;
import com.portfolio.api.service.ContactMessageService;
import com.portfolio.api.service.ExperienceService;
import com.portfolio.api.service.ProjectService;
import com.portfolio.api.service.SkillService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
@SecurityRequirement(name = "Bearer Authentication")
@Tag(name = "Admin API", description = "Admin endpoints for managing portfolio content")
public class AdminController {
    
    private final ProjectService projectService;
    private final ExperienceService experienceService;
    private final SkillService skillService;
    private final ContactMessageService contactMessageService;
    
    // Project Management
    @PostMapping("/projects")
    @Operation(summary = "Create project", description = "Create a new project")
    public ResponseEntity<ApiResponseDto<ProjectResponseDto>> createProject(
            @Valid @RequestBody ProjectRequestDto requestDto) {
        ProjectResponseDto response = projectService.createProject(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDto.success("Project created successfully", response));
    }
    
    @PutMapping("/projects/{id}")
    @Operation(summary = "Update project", description = "Update an existing project")
    public ResponseEntity<ApiResponseDto<ProjectResponseDto>> updateProject(
            @Parameter(description = "Project ID") @PathVariable Long id,
            @Valid @RequestBody ProjectRequestDto requestDto) {
        ProjectResponseDto response = projectService.updateProject(id, requestDto);
        return ResponseEntity.ok(ApiResponseDto.success("Project updated successfully", response));
    }
    
    @DeleteMapping("/projects/{id}")
    @Operation(summary = "Delete project", description = "Delete a project")
    public ResponseEntity<ApiResponseDto<String>> deleteProject(
            @Parameter(description = "Project ID") @PathVariable Long id) {
        projectService.deleteProject(id);
        return ResponseEntity.ok(ApiResponseDto.success("Project deleted successfully", null));
    }
    
    // Experience Management
    @PostMapping("/experiences")
    @Operation(summary = "Create experience", description = "Create a new work experience")
    public ResponseEntity<ApiResponseDto<ExperienceResponseDto>> createExperience(
            @Valid @RequestBody ExperienceRequestDto requestDto) {
        ExperienceResponseDto response = experienceService.createExperience(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDto.success("Experience created successfully", response));
    }
    
    @PutMapping("/experiences/{id}")
    @Operation(summary = "Update experience", description = "Update an existing experience")
    public ResponseEntity<ApiResponseDto<ExperienceResponseDto>> updateExperience(
            @Parameter(description = "Experience ID") @PathVariable Long id,
            @Valid @RequestBody ExperienceRequestDto requestDto) {
        ExperienceResponseDto response = experienceService.updateExperience(id, requestDto);
        return ResponseEntity.ok(ApiResponseDto.success("Experience updated successfully", response));
    }
    
    @DeleteMapping("/experiences/{id}")
    @Operation(summary = "Delete experience", description = "Delete an experience")
    public ResponseEntity<ApiResponseDto<String>> deleteExperience(
            @Parameter(description = "Experience ID") @PathVariable Long id) {
        experienceService.deleteExperience(id);
        return ResponseEntity.ok(ApiResponseDto.success("Experience deleted successfully", null));
    }
    
    // Skill Management
    @PostMapping("/skills")
    @Operation(summary = "Create skill", description = "Create a new skill")
    public ResponseEntity<ApiResponseDto<SkillResponseDto>> createSkill(
            @Valid @RequestBody SkillRequestDto requestDto) {
        SkillResponseDto response = skillService.createSkill(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDto.success("Skill created successfully", response));
    }
    
    @PutMapping("/skills/{id}")
    @Operation(summary = "Update skill", description = "Update an existing skill")
    public ResponseEntity<ApiResponseDto<SkillResponseDto>> updateSkill(
            @Parameter(description = "Skill ID") @PathVariable Long id,
            @Valid @RequestBody SkillRequestDto requestDto) {
        SkillResponseDto response = skillService.updateSkill(id, requestDto);
        return ResponseEntity.ok(ApiResponseDto.success("Skill updated successfully", response));
    }
    
    @DeleteMapping("/skills/{id}")
    @Operation(summary = "Delete skill", description = "Delete a skill")
    public ResponseEntity<ApiResponseDto<String>> deleteSkill(
            @Parameter(description = "Skill ID") @PathVariable Long id) {
        skillService.deleteSkill(id);
        return ResponseEntity.ok(ApiResponseDto.success("Skill deleted successfully", null));
    }
    
    // Contact Message Management
    @GetMapping("/messages")
    @Operation(summary = "Get all messages", description = "Retrieve all contact messages")
    public ResponseEntity<ApiResponseDto<List<ContactMessageResponseDto>>> getAllMessages() {
        List<ContactMessageResponseDto> messages = contactMessageService.getAllMessages();
        return ResponseEntity.ok(ApiResponseDto.success(messages));
    }
    
    @GetMapping("/messages/unread")
    @Operation(summary = "Get unread messages", description = "Retrieve unread contact messages")
    public ResponseEntity<ApiResponseDto<List<ContactMessageResponseDto>>> getUnreadMessages() {
        List<ContactMessageResponseDto> messages = contactMessageService.getUnreadMessages();
        return ResponseEntity.ok(ApiResponseDto.success(messages));
    }
    
    @GetMapping("/messages/{id}")
    @Operation(summary = "Get message by ID", description = "Retrieve a specific contact message")
    public ResponseEntity<ApiResponseDto<ContactMessageResponseDto>> getMessageById(
            @Parameter(description = "Message ID") @PathVariable Long id) {
        ContactMessageResponseDto message = contactMessageService.getMessageById(id);
        return ResponseEntity.ok(ApiResponseDto.success(message));
    }
    
    @PutMapping("/messages/{id}/read")
    @Operation(summary = "Mark message as read", description = "Mark a contact message as read")
    public ResponseEntity<ApiResponseDto<ContactMessageResponseDto>> markMessageAsRead(
            @Parameter(description = "Message ID") @PathVariable Long id) {
        ContactMessageResponseDto response = contactMessageService.markAsRead(id);
        return ResponseEntity.ok(ApiResponseDto.success("Message marked as read", response));
    }
    
    @PutMapping("/messages/{id}/unread")
    @Operation(summary = "Mark message as unread", description = "Mark a contact message as unread")
    public ResponseEntity<ApiResponseDto<ContactMessageResponseDto>> markMessageAsUnread(
            @Parameter(description = "Message ID") @PathVariable Long id) {
        ContactMessageResponseDto response = contactMessageService.markAsUnread(id);
        return ResponseEntity.ok(ApiResponseDto.success("Message marked as unread", response));
    }
    
    @DeleteMapping("/messages/{id}")
    @Operation(summary = "Delete message", description = "Delete a contact message")
    public ResponseEntity<ApiResponseDto<String>> deleteMessage(
            @Parameter(description = "Message ID") @PathVariable Long id) {
        contactMessageService.deleteMessage(id);
        return ResponseEntity.ok(ApiResponseDto.success("Message deleted successfully", null));
    }
    
    @GetMapping("/messages/unread/count")
    @Operation(summary = "Get unread message count", description = "Get the count of unread messages")
    public ResponseEntity<ApiResponseDto<Long>> getUnreadMessageCount() {
        long count = contactMessageService.getUnreadCount();
        return ResponseEntity.ok(ApiResponseDto.success(count));
    }
}
