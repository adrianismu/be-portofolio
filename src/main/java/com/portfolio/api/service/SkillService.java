package com.portfolio.api.service;

import com.portfolio.api.dto.request.SkillRequestDto;
import com.portfolio.api.dto.response.SkillResponseDto;
import com.portfolio.api.entity.Skill;
import com.portfolio.api.exception.ResourceNotFoundException;
import com.portfolio.api.repository.SkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class SkillService {
    
    private final SkillRepository skillRepository;
    
    public List<SkillResponseDto> getAllSkills() {
        return skillRepository.findAllByOrderByDisplayOrderAsc()
                .stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }
    
    public List<SkillResponseDto> getSkillsByCategory(Skill.SkillCategory category) {
        return skillRepository.findByCategoryOrderByDisplayOrderAsc(category)
                .stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }
    
    public SkillResponseDto getSkillById(Long id) {
        Skill skill = skillRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Skill", "id", id));
        return convertToResponseDto(skill);
    }
    
    public SkillResponseDto createSkill(SkillRequestDto requestDto) {
        Skill skill = convertToEntity(requestDto);
        Skill savedSkill = skillRepository.save(skill);
        return convertToResponseDto(savedSkill);
    }
    
    public SkillResponseDto updateSkill(Long id, SkillRequestDto requestDto) {
        Skill skill = skillRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Skill", "id", id));
        
        updateSkillFromDto(skill, requestDto);
        Skill updatedSkill = skillRepository.save(skill);
        return convertToResponseDto(updatedSkill);
    }
    
    public void deleteSkill(Long id) {
        Skill skill = skillRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Skill", "id", id));
        skillRepository.delete(skill);
    }
    
    private Skill convertToEntity(SkillRequestDto dto) {
        Skill skill = new Skill();
        skill.setName(dto.getName());
        skill.setCategory(dto.getCategory());
        skill.setProficiencyLevel(dto.getProficiencyLevel());
        skill.setIconUrl(dto.getIconUrl());
        skill.setDisplayOrder(dto.getDisplayOrder());
        return skill;
    }
    
    private void updateSkillFromDto(Skill skill, SkillRequestDto dto) {
        skill.setName(dto.getName());
        skill.setCategory(dto.getCategory());
        skill.setProficiencyLevel(dto.getProficiencyLevel());
        skill.setIconUrl(dto.getIconUrl());
        skill.setDisplayOrder(dto.getDisplayOrder());
    }
    
    private SkillResponseDto convertToResponseDto(Skill skill) {
        SkillResponseDto dto = new SkillResponseDto();
        dto.setId(skill.getId());
        dto.setName(skill.getName());
        dto.setCategory(skill.getCategory());
        dto.setProficiencyLevel(skill.getProficiencyLevel());
        dto.setIconUrl(skill.getIconUrl());
        dto.setDisplayOrder(skill.getDisplayOrder());
        dto.setCreatedAt(skill.getCreatedAt());
        dto.setUpdatedAt(skill.getUpdatedAt());
        return dto;
    }
}
