package com.pm.hookflow.event.dto;

import java.time.Instant;
import java.util.Map;

public class EventResponse {

    private Long id;
    private Long workspaceId;
    private String eventType;
    private Map<String, Object> payload;
    private Instant createdAt;

    public EventResponse(Long id, Long workspaceId, String eventType,
                         Map<String, Object> payload, Instant createdAt) {
        this.id = id;
        this.workspaceId = workspaceId;
        this.eventType = eventType;
        this.payload = payload;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public Long getWorkspaceId() {
        return workspaceId;
    }

    public String getEventType() {
        return eventType;
    }

    public Map<String, Object> getPayload() {
        return payload;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}