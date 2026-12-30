package com.briefready.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "project_briefs")
public class ProjectBrief {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String title;

    @Column(nullable = false, columnDefinition = "LONGTEXT")
    private String originalRequest;

    @Column(nullable = false, columnDefinition = "LONGTEXT")
    private String briefMarkdown;

    private LocalDateTime createdAt;

    public ProjectBrief() {
    }

    @PrePersist
    public void setCreationTime() {
        createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getOriginalRequest() {
        return originalRequest;
    }

    public void setOriginalRequest(String originalRequest) {
        this.originalRequest = originalRequest;
    }

    public String getBriefMarkdown() {
        return briefMarkdown;
    }

    public void setBriefMarkdown(String briefMarkdown) {
        this.briefMarkdown = briefMarkdown;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}