package com.portfolio.api.service;

import com.portfolio.api.dto.request.ProjectRequestDto;
import com.portfolio.api.dto.response.ProjectResponseDto;
import com.portfolio.api.entity.Project;
import com.portfolio.api.exception.ResourceNotFoundException;
import com.portfolio.api.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ProjectService {
    
    private final ProjectRepository projectRepository;
    
    public List<ProjectResponseDto> getAllProjects() {
        return projectRepository.findAllByOrderByDisplayOrderAsc()
                .stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }
    
    public List<ProjectResponseDto> getFeaturedProjects() {
        return projectRepository.findByIsFeaturedTrueOrderByDisplayOrderAsc()
                .stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }
    
    public ProjectResponseDto getProjectById(Long id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project", "id", id));
        return convertToResponseDto(project);
    }
    
    public ProjectResponseDto createProject(ProjectRequestDto requestDto) {
        Project project = convertToEntity(requestDto);
        Project savedProject = projectRepository.save(project);
        return convertToResponseDto(savedProject);
    }
    
    public ProjectResponseDto updateProject(Long id, ProjectRequestDto requestDto) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project", "id", id));
        
        updateProjectFromDto(project, requestDto);
        Project updatedProject = projectRepository.save(project);
        return convertToResponseDto(updatedProject);
    }
    
    public void deleteProject(Long id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project", "id", id));
        projectRepository.delete(project);
    }
    
    public List<ProjectResponseDto> searchProjects(String keyword) {
        return projectRepository.findByKeyword(keyword)
                .stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }
    
    public List<ProjectResponseDto> getProjectsByTechnologies(List<String> technologies) {
        return projectRepository.findByTechnologiesIn(technologies)
                .stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }
    
    private Project convertToEntity(ProjectRequestDto dto) {
        Project project = new Project();
        project.setTitle(dto.getTitle());
        project.setDescription(dto.getDescription());
        project.setImageUrl(dto.getImageUrl());
        project.setRepoUrl(dto.getRepoUrl());
        project.setDemoUrl(dto.getDemoUrl());
        project.setTechnologies(dto.getTechnologies());
        project.setIsFeatured(dto.getIsFeatured() != null ? dto.getIsFeatured() : false);
        project.setDisplayOrder(dto.getDisplayOrder());
        return project;
    }
    
    private void updateProjectFromDto(Project project, ProjectRequestDto dto) {
        project.setTitle(dto.getTitle());
        project.setDescription(dto.getDescription());
        project.setImageUrl(dto.getImageUrl());
        project.setRepoUrl(dto.getRepoUrl());
        project.setDemoUrl(dto.getDemoUrl());
        project.setTechnologies(dto.getTechnologies());
        project.setIsFeatured(dto.getIsFeatured() != null ? dto.getIsFeatured() : false);
        project.setDisplayOrder(dto.getDisplayOrder());
    }
    
    private ProjectResponseDto convertToResponseDto(Project project) {
        ProjectResponseDto dto = new ProjectResponseDto();
        dto.setId(project.getId());
        dto.setTitle(project.getTitle());
        dto.setDescription(project.getDescription());
        dto.setImageUrl(project.getImageUrl());
        dto.setRepoUrl(project.getRepoUrl());
        dto.setDemoUrl(project.getDemoUrl());
        dto.setTechnologies(project.getTechnologies());
        dto.setIsFeatured(project.getIsFeatured());
        dto.setDisplayOrder(project.getDisplayOrder());
        dto.setCreatedAt(project.getCreatedAt());
        dto.setUpdatedAt(project.getUpdatedAt());
        return dto;
    }
}
