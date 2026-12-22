package com.pm.hookflow.endpoint;

import com.pm.hookflow.exception.ResourceNotFoundException;
import com.pm.hookflow.endpoint.dto.EndpointRequest;
import com.pm.hookflow.endpoint.dto.EndpointResponse;
import com.pm.hookflow.workspace.Workspace;
import com.pm.hookflow.workspace.WorkspaceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;

@Service
public class EndpointService {

    @Autowired
    private final EndpointRepository endpointRepository;
    private final WorkspaceRepository workspaceRepository;

    public EndpointService(EndpointRepository endpointRepository, WorkspaceRepository workspaceRepository) {
        this.endpointRepository = endpointRepository;
        this.workspaceRepository = workspaceRepository;
    }

    public EndpointResponse createEndpoint(EndpointRequest endpointRequest,Long workspaceId,Long userId) {
        Workspace workspace = workspaceRepository.findByIdAndOwnerId(workspaceId,userId).orElseThrow(
                ()-> new ResourceNotFoundException("Workspace not found"));
        Endpoint endpoint = new Endpoint();
        endpoint.setUrl(endpointRequest.getUrl());
        endpoint.setWorkspace(workspace);

        SecureRandom secureRandom = new SecureRandom();
        byte[] secretBytes = new byte[32];
        secureRandom.nextBytes(secretBytes);

        String secret = new String(Base64.getEncoder().encode(secretBytes));
        endpoint.setSecret(secret);


        endpoint.setCreatedAt(Instant.now());

        Endpoint savedEndpoint = endpointRepository.save(endpoint);


        return new EndpointResponse(
                savedEndpoint.getId(),
                savedEndpoint.getUrl(),
                savedEndpoint.getWorkspace().getId(),
                savedEndpoint.getCreatedAt()
        );
    }
}
