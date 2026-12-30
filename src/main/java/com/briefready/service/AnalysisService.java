package com.briefready.service;

import org.springframework.stereotype.Service;

import com.briefready.ai.AiAnalysisService;
import com.briefready.dto.AnalysisResponse;

@Service
public class AnalysisService {

    private final AiAnalysisService aiAnalysisService;

    public AnalysisService(AiAnalysisService aiAnalysisService) {
        this.aiAnalysisService = aiAnalysisService;
    }

    public AnalysisResponse analyze(String description) {
        return aiAnalysisService.analyze(description);
    }
}