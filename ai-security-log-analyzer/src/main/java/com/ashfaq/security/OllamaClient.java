package com.ashfaq.security;

import java.net.URI;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class OllamaClient {

    private final HttpClient client;
    private final ObjectMapper mapper;

    public OllamaClient(HttpClient client, ObjectMapper mapper){
        this.client = client;
        this.mapper = mapper;
    }

    public String generateResponse(String prompt) throws Exception{
            Map<String, Object> requestBody = Map.of("model","qwen2.5:3b","prompt", prompt,"stream", false);

            String json = mapper.writeValueAsString(requestBody);

            HttpRequest request = HttpRequest.newBuilder().uri(URI.create("http://localhost:11434/api/generate")).
            header("content-type", "application/json").POST(HttpRequest.BodyPublishers.ofString(json)).build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200){
                throw new RuntimeException("Ollama Api error" + response.body());
            }

            JsonNode result = mapper.readTree(response.body());

            return result.get("response").asText();
    }
    
}
