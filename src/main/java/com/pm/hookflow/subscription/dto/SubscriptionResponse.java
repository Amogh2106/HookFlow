package com.pm.hookflow.subscription.dto;

public class SubscriptionResponse {

    private Long id;
    private Long endpointId;
    private String eventType;

    public SubscriptionResponse(Long id, Long endpointId, String eventType) {
        this.id = id;
        this.endpointId = endpointId;
        this.eventType = eventType;
    }

    public SubscriptionResponse() {
    }

    public Long getId() {
        return id;
    }


    public Long getEndpointId() {
        return endpointId;
    }


    public String getEventType() {
        return eventType;
    }


}
