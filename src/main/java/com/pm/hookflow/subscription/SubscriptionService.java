package com.pm.hookflow.subscription;

import com.pm.hookflow.endpoint.Endpoint;
import com.pm.hookflow.endpoint.EndpointRepository;
import com.pm.hookflow.exception.DuplicateResourceException;
import com.pm.hookflow.exception.ResourceNotFoundException;
import com.pm.hookflow.subscription.dto.SubscriptionRequest;
import com.pm.hookflow.subscription.dto.SubscriptionResponse;
import com.pm.hookflow.workspace.Workspace;
import com.pm.hookflow.workspace.WorkspaceRepository;
import org.springframework.stereotype.Service;

@Service
public class SubscriptionService {

    private final EndpointRepository endpointRepository;
    private final SubscriptionRepository subscriptionRepository;
    private final WorkspaceRepository workspaceRepository;

    public SubscriptionService(SubscriptionRepository subscriptionRepository, EndpointRepository endpointRepository, WorkspaceRepository workspaceRepository) {
        this.subscriptionRepository = subscriptionRepository;
        this.endpointRepository = endpointRepository;
        this.workspaceRepository = workspaceRepository;
    }

    public SubscriptionResponse createSubscription(SubscriptionRequest subscriptionRequest,Long userId,Long endpointId) {

        Endpoint endpoint = endpointRepository.findById(endpointId).orElseThrow(
                () -> new ResourceNotFoundException("Endpoint not found")
        );


        Long workspaceId = endpoint.getWorkspace().getId();
        workspaceRepository.findByIdAndOwnerId(workspaceId, userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Endpoint not found")
                );


        if (subscriptionRepository.existsByEndpoint_IdAndEventType(
                endpointId,
                subscriptionRequest.getEventType())) {

            throw new DuplicateResourceException("Subscription already exists");
        }


        Subscription subscription = new Subscription();

        subscription.setEndpoint(endpoint);
        subscription.setEventType(subscriptionRequest.getEventType());

        Subscription savedSubscription = subscriptionRepository.save(subscription);

        return new SubscriptionResponse(
            savedSubscription.getId(),
            savedSubscription.getEndpoint().getId(),
            savedSubscription.getEventType()
        );

    }
}
