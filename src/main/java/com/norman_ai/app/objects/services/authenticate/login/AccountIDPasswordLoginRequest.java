package com.norman_ai.app.objects.services.authenticate.login;

import com.norman_ai.app.objects.JsonSerializable;

import java.util.Map;

// Specific request types
public record AccountIDPasswordLoginRequest(String accountId, String password) implements JsonSerializable {
    @Override
    public Map<String, Object> toJson() {
        return Map.of("account_id", accountId, "password", password);
    }
}
