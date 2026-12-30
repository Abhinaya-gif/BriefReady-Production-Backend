package com.briefready.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.briefready.dto.BriefResponse;
import com.briefready.service.BriefService;

@RestController
@RequestMapping("/api/briefs")
public class BriefController {

    private final BriefService briefService;

    public BriefController(BriefService briefService) {
        this.briefService = briefService;
    }

    @PostMapping
    public ResponseEntity<BriefResponse> saveBrief(
            @RequestBody BriefResponse request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(briefService.saveBrief(request));
    }

    @GetMapping
    public ResponseEntity<List<BriefResponse>> getAllBriefs() {

        return ResponseEntity.ok(briefService.getAllBriefs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BriefResponse> getBrief(@PathVariable Long id) {

        return ResponseEntity.ok(briefService.getBriefById(id));
    }
}