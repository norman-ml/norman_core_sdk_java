package com.norman_ai.app.clients;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.norman_ai.app.utils.ConfigLoader;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;
import java.util.Objects;

public class NormanHttpClient {
    private final HttpClient httpClient;
    private static final String BASE_URL = ConfigLoader.get("http.baseUrl");
    private static final ObjectMapper mapper = new ObjectMapper();

    public NormanHttpClient() {
        this.httpClient = HttpClient.newHttpClient();
    }

    private HttpRequest createHttpRequest(String method, String endpoint, String token, String requestBody) {
        HttpRequest.Builder httpRequestBuilder = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + endpoint))
                .method(method, HttpRequest.BodyPublishers.ofString(requestBody))
                .header("Content-Type", "application/json");

        if (token != null && !token.isEmpty()) {
            httpRequestBuilder.header("Authorization", "Bearer " + token);
        }

        return httpRequestBuilder.build();
    }

    private Map request(String method, String endpoint, String token, Map<String, Object> json) throws IOException, InterruptedException {
        HttpRequest httpRequest = createHttpRequest(method, endpoint, token, mapper.writeValueAsString(json));
        HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() != 200) {
            throw new RuntimeException("HTTP error: " + response.statusCode() + " - " + response.body());
        }
        String responseBody = Objects.requireNonNull(response.body());

        try {
            return mapper.readValue(responseBody, Map.class);
        } catch (Exception e) {
            throw new RuntimeException("Invalid JSON", e);
        }
    }

    public Map get(String endpoint, String token, Map<String, Object> json) throws IOException, InterruptedException {
        return request("GET", endpoint, token, json);
    }

    public Map post(String endpoint, String token, Map<String, Object> json) throws IOException, InterruptedException {
        return request("POST", endpoint, token, json);
    }

    public Map put(String endpoint, String token, Map<String, Object> json) throws IOException, InterruptedException {
        return request("PUT", endpoint, token, json);
    }

    public Map delete(String endpoint, String token, Map<String, Object> json) throws IOException, InterruptedException {
        return request("DELETE", endpoint, token, json);
    }

    public Map patch(String endpoint, String token, Map<String, Object> json) throws IOException, InterruptedException {
        return request("PATCH", endpoint, token, json);
    }

    public InputStream stream(String endpoint, String token, Map<String, Object> json) throws IOException, InterruptedException {
        HttpRequest httpRequest = createHttpRequest("GET", endpoint, token, mapper.writeValueAsString(json));
        HttpResponse<InputStream> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofInputStream());
        if (response.statusCode() != 200) {
            throw new RuntimeException("HTTP error: " + response.statusCode() + " - " + response.body());
        }
        return Objects.requireNonNull(response.body());
    }
}
