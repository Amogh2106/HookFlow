package com.pm.hookflow.event;

import com.pm.hookflow.event.dto.EventRequest;
import com.pm.hookflow.event.dto.EventResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/workspaces/{workspaceId}/events")
@SecurityRequirement(name = "bearerAuth")
public class EventController {

    private final EventService eventService;
    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping
    public EventResponse createEvent(
            @RequestBody @Valid EventRequest request,
            @PathVariable Long workspaceId,
            Authentication authentication) {

        Long userId = (Long) authentication.getPrincipal();

        return eventService.createEvent(request, workspaceId, userId);
    }
}
