package com.project.disease.service;



import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class AiSqlService 
{

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${HUGGINGFACE_API_KEY}")
    private String apiKey;

    public String generateSql(String userRequest) 
    {

        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException("HUGGINGFACE_API_KEY not configured");
        }

        String url = "https://router.huggingface.co/v1/chat/completions";

        // 🔥 STRICT PROMPT
        String prompt = """


Generate response  for:
""" + userRequest;

        // 🔥 Request body
        Map<String, Object> body = new HashMap<>();
        body.put("model", "meta-llama/Llama-3.1-8B-Instruct");
        body.put("temperature",0);

        List<Map<String, String>> messages = new ArrayList<>();

        Map<String, String> userMessage = new HashMap<>();
        userMessage.put("role", "user");
        userMessage.put("content", prompt);

        messages.add(userMessage);
        body.put("messages", messages);

        // 🔥 Headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        HttpEntity<Map<String, Object>> request =
                new HttpEntity<>(body, headers);

    
        try {
            ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);
            return response.getBody();
        } catch (org.springframework.web.client.HttpStatusCodeException e) {
            System.err.println("Hugging Face API Error: " + e.getStatusCode() + " - " + e.getResponseBodyAsString());
            return "Hugging Face API Error: " + e.getStatusCode() + " (You might be rate-limited or the model is loading)";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error communicating with the AI service: " + e.getMessage();
        }


           
    }

    private void validateSql(String sql) {

        String lower = sql.toLowerCase();

        // if (sql.isBlank()) {
        //     throw new IllegalArgumentException("AI returned empty SQL");
        // }

        // if (!lower.startsWith("select")) {
        //     throw new IllegalArgumentException("Only SELECT statements allowed");
        // }

        // if (lower.matches(".*\\b(drop|delete|update|insert|alter|truncate|create)\\b.*")) {
        //     throw new IllegalArgumentException("Dangerous SQL detected");
        // }

        // if (!lower.contains("employees")) {
        //     throw new IllegalArgumentException("Only employees table is allowed");
        // }
    }
}