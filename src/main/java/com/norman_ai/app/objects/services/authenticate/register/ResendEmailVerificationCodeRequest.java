package com.norman_ai.app.objects.services.authenticate.register;

import com.norman_ai.app.objects.JsonSerializable;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public record ResendEmailVerificationCodeRequest(String accountId, Optional<String> secondToken, String email) implements JsonSerializable {
    @Override
    public Map<String, Object> toJson() {
        Map<String, Object> json = new HashMap<>();
        json.put("accountId", accountId);
        secondToken.ifPresent(token -> json.put("secondToken", token));
        json.put("email", email);
        return json;
    }
}
