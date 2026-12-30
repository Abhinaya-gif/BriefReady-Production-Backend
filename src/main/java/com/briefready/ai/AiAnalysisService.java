
package com.briefready.ai;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.briefready.dto.AnalysisResponse;
import tools.jackson.databind.ObjectMapper;

@Service
public class AiAnalysisService {

    @Value("${gemini.api-key:}")
    private String apiKey;

    @Value("${gemini.model:gemini-2.5-flash}")
    private String model;

    private final RestClient restClient;
    private final ObjectMapper objectMapper;

    public AiAnalysisService(ObjectMapper objectMapper) {
        this.restClient = RestClient.builder()
                .baseUrl("https://generativelanguage.googleapis.com")
                .build();
        this.objectMapper = objectMapper;
    }

    public AnalysisResponse analyze(String description) {
        try {
            if (apiKey == null || apiKey.isBlank()) {
                throw new IllegalStateException(
                        "Gemini API key is not configured.");
            }

            String prompt = """
                You are BriefReady, an intelligent project requirement analyst.

                Analyze the following client project request.

                Return ONLY valid JSON with these fields:
                {
                  "title": "short project title",
                  "confirmed": [
                    {
                      "title": "requirement",
                      "evidence": "evidence from request",
                      "detail": "short explanation"
                    }
                  ],
                  "unclear": [
                    {
                      "title": "unclear requirement",
                      "evidence": "relevant text",
                      "detail": "what needs clarification"
                    }
                  ],
                  "missing": ["missing requirement"],
                  "questions": ["question to ask the client"]
                }

                Rules:
                - Never invent requirements.
                - Confirmed items must be directly supported by the request.
                - Put vague requirements under unclear.
                - Identify important missing information.
                - Ask useful clarification questions.
                - Return empty arrays when there are no items.

                Client request:
                """ + description;

            Map<String, Object> request = Map.of(
                    "contents", List.of(
                            Map.of(
                                    "parts", List.of(
                                            Map.of("text", prompt)
                                    )
                            )
                    ),
                    "generationConfig", Map.of(
                            "responseMimeType", "application/json",
                            "temperature", 0.2
                    )
            );

            Map<?, ?> response = restClient.post()
                    .uri("/v1beta/models/" + model
                            + ":generateContent?key=" + apiKey)
                    .body(request)
                    .retrieve()
                    .body(Map.class);

            List<?> candidates =
                    (List<?>) response.get("candidates");

            Map<?, ?> candidate =
                    (Map<?, ?>) candidates.get(0);

            Map<?, ?> content =
                    (Map<?, ?>) candidate.get("content");

            List<?> parts =
                    (List<?>) content.get("parts");

            Map<?, ?> part =
                    (Map<?, ?>) parts.get(0);

            String json = (String) part.get("text");

            return objectMapper.readValue(
                    json, AnalysisResponse.class);

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Gemini error: " + e.getMessage(), e);
        }
    }
}
