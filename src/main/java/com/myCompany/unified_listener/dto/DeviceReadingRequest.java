package com.myCompany.unified_listener.dto;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;

import java.util.LinkedHashMap;
import java.util.Map;



public class DeviceReadingRequest {

    @NotBlank(message = "id is required and must be a non-empty string")
    private String id;

    @NotNull(message = "tms is required and must be a valid number")
    private Long tms;

    private final Map<String, Object> optionalFields = new LinkedHashMap<>();

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Long getTms() {
        return tms;
    }

    public void setTms(Long tms) {
        this.tms = tms;
    }

    @JsonAnySetter
    public void setOptionalField(String key, Object value) {
        if ("id".equals(key) || "tms".equals(key)) {
            return;
        }
        optionalFields.put(key, value);
    }

    @JsonAnyGetter
    public Map<String, Object> getOptionalFields() {
        return optionalFields;
    }

    public Map<String, Object> toKafkaPayload() {
        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("id", id);
        payload.put("tms", tms);
        payload.putAll(optionalFields);
        return payload;
    }
}
