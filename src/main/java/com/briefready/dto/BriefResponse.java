package com.briefready.dto;

import java.time.LocalDateTime;

public class BriefResponse {

    private Long id;
    private String title;
    private String originalRequest;
    private String briefMarkdown;
    private LocalDateTime createdAt;

    public BriefResponse() {
    }

    public BriefResponse(Long id, String title, String originalRequest,
                         String briefMarkdown, LocalDateTime createdAt) {
        this.id = id;
        this.title = title;
        this.originalRequest = originalRequest;
        this.briefMarkdown = briefMarkdown;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getOriginalRequest() {
        return originalRequest;
    }

    public String getBriefMarkdown() {
        return briefMarkdown;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}