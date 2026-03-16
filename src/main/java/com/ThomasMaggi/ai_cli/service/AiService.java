package com.ThomasMaggi.ai_cli.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class AiService {

    private static final String API_URL = "https://api.groq.com/openai/v1/chat/completions";
    private final String apiKey;
    private final RestClient restClient;
    private final ObjectMapper objectMapper;

    public AiService() {
        this.apiKey = System.getenv("GROQ_API_KEY");
        this.restClient = RestClient.create();
        this.objectMapper = new ObjectMapper();
    }

    public String ask(String prompt) {
        try {
            String requestBody = """
                {
                    "model": "llama-3.3-70b-versatile",
                    "messages": [{
                        "role": "user",
                        "content": "%s"
                    }]
                }
                """.formatted(prompt.replace("\"", "\\\""));

            String response = restClient.post()
                    .uri(API_URL)
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + apiKey)
                    .body(requestBody)
                    .retrieve()
                    .body(String.class);

            JsonNode root = objectMapper.readTree(response);
            return root.path("choices")
                    .get(0)
                    .path("message")
                    .path("content")
                    .asText();

        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}
