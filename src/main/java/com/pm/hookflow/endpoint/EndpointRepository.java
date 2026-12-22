package com.pm.hookflow.endpoint;

import com.pm.hookflow.workspace.Workspace;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EndpointRepository extends JpaRepository<Endpoint, Long> {
    public List<Endpoint> findByWorkspace_Id(Long workspaceId);
}
