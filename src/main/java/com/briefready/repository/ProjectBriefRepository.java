package com.briefready.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.briefready.entity.ProjectBrief;

public interface ProjectBriefRepository
        extends JpaRepository<ProjectBrief, Long> {
}