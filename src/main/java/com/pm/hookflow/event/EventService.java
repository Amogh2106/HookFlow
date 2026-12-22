package com.pm.hookflow.event;

import com.pm.hookflow.event.dto.EventRequest;
import com.pm.hookflow.event.dto.EventResponse;
import com.pm.hookflow.exception.ResourceNotFoundException;
import com.pm.hookflow.subscription.Subscription;
import com.pm.hookflow.subscription.SubscriptionRepository;
import com.pm.hookflow.workspace.Workspace;
import com.pm.hookflow.workspace.WorkspaceRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class EventService {
    private final EventRepository eventRepository;
    private final WorkspaceRepository workspaceRepository;
    private final SubscriptionRepository subscriptionRepository;

    public EventService(EventRepository eventRepository,
                        WorkspaceRepository workspaceRepository,
                        SubscriptionRepository subscriptionRepository) {
        this.eventRepository = eventRepository;
        this.workspaceRepository = workspaceRepository;
        this.subscriptionRepository = subscriptionRepository;
    }

    @Transactional
    public EventResponse createEvent(EventRequest request,
                                     Long workspaceId,
                                     Long userId){
            Workspace workspace = workspaceRepository.findByIdAndOwnerId(workspaceId,userId)
                    .orElseThrow(() -> new ResourceNotFoundException("Workspace not found"));

        Event event = new Event();
        event.setWorkspace(workspace);
        event.setEventType(request.getEventType());
        event.setPayload(request.getPayload());
        event.setCreatedAt(Instant.now());

        Event savedEvent = eventRepository.save(event);

        List<Subscription> matchingSubscriptions =
                subscriptionRepository
                        .findByEventTypeAndEndpoint_Workspace_Id(
                                savedEvent.getEventType(),
                                workspaceId
                        );

        matchingSubscriptions.forEach(subscription ->
                System.out.println(
                        "Matched endpoint: " +
                                subscription.getEndpoint().getUrl()
                )
        );

        return new EventResponse(
                savedEvent.getId(),
                savedEvent.getWorkspace().getId(),
                savedEvent.getEventType(),
                savedEvent.getPayload(),
                savedEvent.getCreatedAt()
        );
    }
}
