package com.portfolio.api.repository;

import com.portfolio.api.entity.Experience;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExperienceRepository extends JpaRepository<Experience, Long> {
    
    List<Experience> findAllByOrderByDisplayOrderAsc();
    
    List<Experience> findByIsCurrentTrueOrderByStartDateDesc();
    
    List<Experience> findAllByOrderByStartDateDesc();
}
