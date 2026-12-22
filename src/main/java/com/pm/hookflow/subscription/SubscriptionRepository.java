package com.pm.hookflow.subscription;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {
    boolean existsByEndpoint_IdAndEventType(
            Long endpointId,
            String eventType
    );
    @EntityGraph(attributePaths = "endpoint")
    List<Subscription> findByEventTypeAndEndpoint_Workspace_Id(
            String eventType,
            Long workspaceId
    );
}
