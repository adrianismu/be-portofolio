package com.portfolio.api.repository;

import com.portfolio.api.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
    
    List<Project> findByIsFeaturedTrueOrderByDisplayOrderAsc();
    
    List<Project> findAllByOrderByDisplayOrderAsc();
    
    @Query("SELECT p FROM Project p WHERE p.title LIKE %:keyword% OR p.description LIKE %:keyword%")
    List<Project> findByKeyword(String keyword);
    
    @Query("SELECT p FROM Project p JOIN p.technologies t WHERE t IN :technologies")
    List<Project> findByTechnologiesIn(List<String> technologies);
}
