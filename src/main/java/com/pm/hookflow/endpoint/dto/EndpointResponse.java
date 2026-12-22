package com.pm.hookflow.endpoint.dto;

import java.time.Instant;

public class EndpointResponse {
    private Long id;
    private String url;
    private Long workspaceId;
    private Instant createdAt;

    public EndpointResponse(Long id, String url, Long workspaceId, Instant createdAt) {
        this.id = id;
        this.url = url;
        this.workspaceId = workspaceId;
        this.createdAt = createdAt;
    }

    public EndpointResponse() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public Long getWorkspaceId() {
        return workspaceId;
    }

    public void setWorkspaceId(Long workspaceId) {
        this.workspaceId = workspaceId;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
