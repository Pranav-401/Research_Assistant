package com.research.assistant;

import java.net.URI;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.util.UriComponentsBuilder;

import tools.jackson.databind.ObjectMapper;

@Service
public class ResearchService {
    @Value("${gemini.api.url}")
    private String geminiApiUrl;

    @Value("${gemini.api.key}")
    private String geminiApiKey;

    private final WebClient webClient;
    
    private final ObjectMapper objectMapper;

    public ResearchService(WebClient.Builder webClientBuilder, ObjectMapper objectMapper) {
        this.webClient = webClientBuilder.build();
        this.objectMapper = objectMapper;
    }

    public String processContent(ResearchRequest request){
        // Build prompt
        String prompt = buildPrompt(request);
        // Query the Ai Model Api
        Map<String, String> requestBody = Map.of(
    "model", "gemini-4-hydrogen",
    "input", prompt
);

    String uri = UriComponentsBuilder
            .fromUriString(geminiApiUrl)
            .queryParam("key", geminiApiKey)
            .build()
            .encode()
            .toUriString();

    String response = webClient.post()
            .uri(URI.create(uri))
            .bodyValue(requestBody)
            .retrieve()
            .bodyToMono(String.class)
            .block();

        // Parse the response

        // Return response
        return extractTextFromResponse(response);
    }
    
    private String extractTextFromResponse(String response) {
        try {
            GeminiResponse geminiResponse =
                    objectMapper.readValue(response, GeminiResponse.class);

            if (geminiResponse.getSteps() != null) {

                for (GeminiResponse.Step step : geminiResponse.getSteps()) {

                    if ("model_output".equals(step.getType())
                            && step.getContent() != null) {

                        for (GeminiResponse.Content content : step.getContent()) {

                            if ("text".equals(content.getType())
                                    && content.getText() != null) {

                                return content.getText();
                            }
                        }
                    }
                }
            }

            return "No Content found in the research";

        } catch (Exception e) {
            return "Error Parsing: " + e.getMessage();
        }
    }
	private String buildPrompt(ResearchRequest request){
        StringBuilder prompt = new StringBuilder();
        switch (request.getOperation()){
            case "summarize" -> prompt.append("Provide a clear and concise summary of the following text in a few sentence:\n\n");
            case "suggest" -> prompt.append("Based on the following content: suggest related topics and further reading. Format the response with headings and bullet points:\n\n");
            default -> throw new IllegalArgumentException("UnKnown Operation:" + request.getOperation());
        }
        prompt.append(request.getContent());
        return prompt.toString();
    }
}
