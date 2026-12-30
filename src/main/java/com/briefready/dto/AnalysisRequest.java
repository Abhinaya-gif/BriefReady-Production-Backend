package com.briefready.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AnalysisRequest {

    @NotBlank(message = "Project request cannot be empty")
    @Size(max = 15000, message = "Project request is too long")
    private String description;

    public AnalysisRequest() {
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}