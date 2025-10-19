package com.norman_ai.app.objects;

import java.util.Map;

public interface JsonSerializable {
    public abstract Map<String, Object> toJson();
}
