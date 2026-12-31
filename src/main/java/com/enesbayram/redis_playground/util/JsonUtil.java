package com.enesbayram.redis_playground.util;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import tools.jackson.databind.DeserializationFeature;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.SerializationFeature;
import tools.jackson.databind.json.JsonMapper;

@Component
public class JsonUtil {

    private final JsonMapper jsonMapper;

    public JsonUtil(JsonMapper jsonMapper) {
        this.jsonMapper = jsonMapper;
    }

    public String toJson(Object value) {
        return jsonMapper.writeValueAsString(value);
    }

    public <T> T fromJson(String json, Class<T> type) {
        return jsonMapper.readValue(json, type);
    }
}
