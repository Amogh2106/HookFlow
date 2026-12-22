package com.pm.hookflow.endpoint;

import com.pm.hookflow.endpoint.dto.EndpointRequest;
import com.pm.hookflow.endpoint.dto.EndpointResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/workspaces/{workspaceId}/endpoints")
@SecurityRequirement(name = "bearerAuth")
public class EndpointController {

    private final EndpointService endpointService;

    public  EndpointController(EndpointService endpointService) {
        this.endpointService = endpointService;
    }

    @PostMapping
    public EndpointResponse createEndpoint(@RequestBody @Valid EndpointRequest endpointRequest, @PathVariable Long workspaceId, Authentication authentication) {
        Long userId = (Long) authentication.getPrincipal();
        return endpointService.createEndpoint(endpointRequest,workspaceId,userId);
    }
}
