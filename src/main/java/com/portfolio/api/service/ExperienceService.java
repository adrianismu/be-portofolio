package com.portfolio.api.service;

import com.portfolio.api.dto.request.ExperienceRequestDto;
import com.portfolio.api.dto.response.ExperienceResponseDto;
import com.portfolio.api.entity.Experience;
import com.portfolio.api.exception.ResourceNotFoundException;
import com.portfolio.api.repository.ExperienceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ExperienceService {
    
    private final ExperienceRepository experienceRepository;
    
    public List<ExperienceResponseDto> getAllExperiences() {
        return experienceRepository.findAllByOrderByDisplayOrderAsc()
                .stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }
    
    public List<ExperienceResponseDto> getCurrentExperiences() {
        return experienceRepository.findByIsCurrentTrueOrderByStartDateDesc()
                .stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }
    
    public List<ExperienceResponseDto> getExperiencesByDate() {
        return experienceRepository.findAllByOrderByStartDateDesc()
                .stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }
    
    public ExperienceResponseDto getExperienceById(Long id) {
        Experience experience = experienceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Experience", "id", id));
        return convertToResponseDto(experience);
    }
    
    public ExperienceResponseDto createExperience(ExperienceRequestDto requestDto) {
        Experience experience = convertToEntity(requestDto);
        Experience savedExperience = experienceRepository.save(experience);
        return convertToResponseDto(savedExperience);
    }
    
    public ExperienceResponseDto updateExperience(Long id, ExperienceRequestDto requestDto) {
        Experience experience = experienceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Experience", "id", id));
        
        updateExperienceFromDto(experience, requestDto);
        Experience updatedExperience = experienceRepository.save(experience);
        return convertToResponseDto(updatedExperience);
    }
    
    public void deleteExperience(Long id) {
        Experience experience = experienceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Experience", "id", id));
        experienceRepository.delete(experience);
    }
    
    private Experience convertToEntity(ExperienceRequestDto dto) {
        Experience experience = new Experience();
        experience.setTitle(dto.getTitle());
        experience.setCompany(dto.getCompany());
        experience.setCompanyUrl(dto.getCompanyUrl());
        experience.setStartDate(dto.getStartDate());
        experience.setEndDate(dto.getEndDate());
        experience.setDescription(dto.getDescription());
        experience.setIsCurrent(dto.getIsCurrent() != null ? dto.getIsCurrent() : false);
        experience.setDisplayOrder(dto.getDisplayOrder());
        return experience;
    }
    
    private void updateExperienceFromDto(Experience experience, ExperienceRequestDto dto) {
        experience.setTitle(dto.getTitle());
        experience.setCompany(dto.getCompany());
        experience.setCompanyUrl(dto.getCompanyUrl());
        experience.setStartDate(dto.getStartDate());
        experience.setEndDate(dto.getEndDate());
        experience.setDescription(dto.getDescription());
        experience.setIsCurrent(dto.getIsCurrent() != null ? dto.getIsCurrent() : false);
        experience.setDisplayOrder(dto.getDisplayOrder());
    }
    
    private ExperienceResponseDto convertToResponseDto(Experience experience) {
        ExperienceResponseDto dto = new ExperienceResponseDto();
        dto.setId(experience.getId());
        dto.setTitle(experience.getTitle());
        dto.setCompany(experience.getCompany());
        dto.setCompanyUrl(experience.getCompanyUrl());
        dto.setStartDate(experience.getStartDate());
        dto.setEndDate(experience.getEndDate());
        dto.setDescription(experience.getDescription());
        dto.setIsCurrent(experience.getIsCurrent());
        dto.setDisplayOrder(experience.getDisplayOrder());
        dto.setCreatedAt(experience.getCreatedAt());
        dto.setUpdatedAt(experience.getUpdatedAt());
        return dto;
    }
}
