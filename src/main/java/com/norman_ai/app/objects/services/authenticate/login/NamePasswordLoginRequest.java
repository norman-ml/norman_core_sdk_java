package com.norman_ai.app.objects.services.authenticate.login;

// Base login request


import com.norman_ai.app.objects.JsonSerializable;

import java.util.Map;

public record NamePasswordLoginRequest(String name, String password) implements JsonSerializable {

    @Override
    public Map<String, Object> toJson() {
        return Map.of("name", name, "password", password);
    }
}
