package com.norman_ai.app.objects.services.authenticate.login;

import com.norman_ai.app.objects.JsonSerializable;

import java.util.Map;

public record ApiKeyLoginRequest(String apiKey) implements JsonSerializable {
    @Override
    public Map<String, Object> toJson() {
        return Map.of("api_key", apiKey);
    }
}
