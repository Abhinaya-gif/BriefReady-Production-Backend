package com.briefready.service;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.briefready.dto.BriefResponse;
import com.briefready.entity.ProjectBrief;
import com.briefready.repository.ProjectBriefRepository;

@Service
public class BriefService {

    private final ProjectBriefRepository repository;

    public BriefService(ProjectBriefRepository repository) {
        this.repository = repository;
    }

    public BriefResponse saveBrief(BriefResponse request) {

        if (request.getTitle() == null ||
                request.getTitle().isBlank() ||
                request.getOriginalRequest() == null ||
                request.getOriginalRequest().isBlank() ||
                request.getBriefMarkdown() == null ||
                request.getBriefMarkdown().isBlank()) {

            throw new IllegalArgumentException(
                    "Title, original request and brief are required.");
        }

        ProjectBrief brief = new ProjectBrief();

        brief.setTitle(request.getTitle());
        brief.setOriginalRequest(request.getOriginalRequest());
        brief.setBriefMarkdown(request.getBriefMarkdown());

        ProjectBrief saved = repository.save(brief);

        return convertToResponse(saved);
    }

    public List<BriefResponse> getAllBriefs() {

        return repository.findAll(
                Sort.by(Sort.Direction.DESC, "createdAt"))
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    public BriefResponse getBriefById(Long id) {

        ProjectBrief brief = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Brief not found with ID: " + id));

        return convertToResponse(brief);
    }

    private BriefResponse convertToResponse(ProjectBrief brief) {

        return new BriefResponse(
                brief.getId(),
                brief.getTitle(),
                brief.getOriginalRequest(),
                brief.getBriefMarkdown(),
                brief.getCreatedAt()
        );
    }
}