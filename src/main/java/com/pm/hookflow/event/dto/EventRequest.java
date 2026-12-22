package com.pm.hookflow.event.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.Map;

public class EventRequest {

    @NotBlank
    @Size(max = 100)
    private String eventType;

    @NotNull
    private Map<String,Object> payload;

    public String getEventType() {
        return eventType;
    }

    public Map<String, Object> getPayload() {
        return payload;
    }

    public EventRequest(String eventType, Map<String, Object> payload) {
        this.eventType = eventType;
        this.payload = payload;
    }

    public EventRequest() {
    }


    public void setEventType(String eventType) {
        this.eventType = eventType;
    }




}
