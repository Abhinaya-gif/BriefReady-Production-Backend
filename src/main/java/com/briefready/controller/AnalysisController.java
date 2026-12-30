package com.briefready.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.briefready.dto.AnalysisRequest;
import com.briefready.dto.AnalysisResponse;
import com.briefready.service.AnalysisService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/analysis")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
public class AnalysisController {

    private final AnalysisService analysisService;

    public AnalysisController(AnalysisService analysisService) {
        this.analysisService = analysisService;
    }

    @PostMapping("/analyze")
    public ResponseEntity<AnalysisResponse> analyze(
            @Valid @RequestBody AnalysisRequest request) {

        AnalysisResponse response =
                analysisService.analyze(request.getDescription());

        return ResponseEntity.ok(response);
    }
}