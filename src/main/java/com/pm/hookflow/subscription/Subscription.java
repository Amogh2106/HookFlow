package com.pm.hookflow.subscription;

import com.pm.hookflow.endpoint.Endpoint;
import jakarta.persistence.*;

@Entity
@Table(name = "subscriptions")
public class Subscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "endpoint_id",nullable = false)
    private Endpoint endpoint;

    @Column(name = "event_type",nullable = false)
    private String eventType;

    public Subscription(long id, Endpoint endpoint, String eventType) {
        this.id = id;
        this.endpoint = endpoint;
        this.eventType = eventType;
    }

    public Subscription() {
    }

    public long getId() {
        return id;
    }

    public Endpoint getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(Endpoint endpoint) {
        this.endpoint = endpoint;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }
}
