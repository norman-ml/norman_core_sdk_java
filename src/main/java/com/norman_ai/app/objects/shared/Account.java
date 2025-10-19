package com.norman_ai.app.objects.shared;

import org.jetbrains.annotations.NotNull;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

public record Account(String id, Date creationTime, String name) {
    public static Account fromJson(Map<String, Object> json) throws ParseException {
        String id = (String) json.get("id");
        SimpleDateFormat isoFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
        Date creationTime = isoFormat.parse((String) json.get("creation_time"));
        String name = (String) json.get("name");
        return new Account(id, creationTime, name);
    }

    @Override
    public @NotNull String toString() {
        return "Account{" +
                "id='" + id + '\'' +
                ", creationTime=" + creationTime +
                ", name='" + name + '\'' +
                '}';
    }
}