package com.portfolio.api.service;

import com.portfolio.api.dto.request.ContactMessageRequestDto;
import com.portfolio.api.dto.response.ContactMessageResponseDto;
import com.portfolio.api.entity.ContactMessage;
import com.portfolio.api.exception.ResourceNotFoundException;
import com.portfolio.api.repository.ContactMessageRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ContactMessageService {
    
    private final ContactMessageRepository contactMessageRepository;
    
    public List<ContactMessageResponseDto> getAllMessages() {
        return contactMessageRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }
    
    public List<ContactMessageResponseDto> getUnreadMessages() {
        return contactMessageRepository.findByIsReadFalseOrderByCreatedAtDesc()
                .stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }
    
    public ContactMessageResponseDto getMessageById(Long id) {
        ContactMessage message = contactMessageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contact Message", "id", id));
        return convertToResponseDto(message);
    }
    
    public ContactMessageResponseDto createMessage(ContactMessageRequestDto requestDto, HttpServletRequest request) {
        ContactMessage message = convertToEntity(requestDto);
        message.setIpAddress(getClientIpAddress(request));
        ContactMessage savedMessage = contactMessageRepository.save(message);
        return convertToResponseDto(savedMessage);
    }
    
    public ContactMessageResponseDto markAsRead(Long id) {
        ContactMessage message = contactMessageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contact Message", "id", id));
        
        message.setIsRead(true);
        ContactMessage updatedMessage = contactMessageRepository.save(message);
        return convertToResponseDto(updatedMessage);
    }
    
    public ContactMessageResponseDto markAsUnread(Long id) {
        ContactMessage message = contactMessageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contact Message", "id", id));
        
        message.setIsRead(false);
        ContactMessage updatedMessage = contactMessageRepository.save(message);
        return convertToResponseDto(updatedMessage);
    }
    
    public void deleteMessage(Long id) {
        ContactMessage message = contactMessageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contact Message", "id", id));
        contactMessageRepository.delete(message);
    }
    
    public long getUnreadCount() {
        return contactMessageRepository.countByIsReadFalse();
    }
    
    private ContactMessage convertToEntity(ContactMessageRequestDto dto) {
        ContactMessage message = new ContactMessage();
        message.setName(dto.getName());
        message.setEmail(dto.getEmail());
        message.setSubject(dto.getSubject());
        message.setMessage(dto.getMessage());
        message.setIsRead(false);
        return message;
    }
    
    private ContactMessageResponseDto convertToResponseDto(ContactMessage message) {
        ContactMessageResponseDto dto = new ContactMessageResponseDto();
        dto.setId(message.getId());
        dto.setName(message.getName());
        dto.setEmail(message.getEmail());
        dto.setSubject(message.getSubject());
        dto.setMessage(message.getMessage());
        dto.setIsRead(message.getIsRead());
        dto.setIpAddress(message.getIpAddress());
        dto.setCreatedAt(message.getCreatedAt());
        return dto;
    }
    
    private String getClientIpAddress(HttpServletRequest request) {
        String[] headerNames = {
            "X-Forwarded-For",
            "Proxy-Client-IP",
            "WL-Proxy-Client-IP",
            "HTTP_X_FORWARDED_FOR",
            "HTTP_X_FORWARDED",
            "HTTP_X_CLUSTER_CLIENT_IP",
            "HTTP_CLIENT_IP",
            "HTTP_FORWARDED_FOR",
            "HTTP_FORWARDED",
            "HTTP_VIA",
            "REMOTE_ADDR"
        };
        
        for (String headerName : headerNames) {
            String value = request.getHeader(headerName);
            if (value != null && !value.isEmpty() && !"unknown".equalsIgnoreCase(value)) {
                return value.split(",")[0].trim();
            }
        }
        
        return request.getRemoteAddr();
    }
}
