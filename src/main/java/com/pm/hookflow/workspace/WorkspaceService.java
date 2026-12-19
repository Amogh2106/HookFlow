package com.pm.hookflow.workspace;

import com.pm.hookflow.exception.ResourceNotFoundException;
import com.pm.hookflow.user.User;
import com.pm.hookflow.user.UserRepository;
import com.pm.hookflow.workspace.dto.WorkspaceRequest;
import com.pm.hookflow.workspace.dto.WorkspaceResponse;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
public class WorkspaceService {
    private final UserRepository userRepository;
    private final WorkspaceRepository workspaceRepository;

    public WorkspaceService(UserRepository userRepository, WorkspaceRepository workspaceRepository) {
        this.userRepository = userRepository;
        this.workspaceRepository = workspaceRepository;
    }

    public WorkspaceResponse createWorkspace(WorkspaceRequest request,Long userId) {

        System.out.println("WORKSPACE CONTROLLER REACHED");

        User user = userRepository.findById(userId).orElseThrow(
                ()-> new ResourceNotFoundException("User not found"));

        Workspace workspace = new Workspace();
        workspace.setName(request.getName());
        workspace.setOwner(user);
        workspace.setCreatedAt(Instant.now());

        Workspace savedWorkspace = workspaceRepository.save(workspace);

        return new WorkspaceResponse(
                savedWorkspace.getId(),
                savedWorkspace.getName(),
                savedWorkspace.getOwner().getId(),
                savedWorkspace.getCreatedAt()
        );
    }

    public List<WorkspaceResponse> getWorkspaces(Long userId) {
        List<Workspace> workspaces = workspaceRepository.findByOwnerId(userId);

        List<WorkspaceResponse> responses = workspaces.stream().map(
                (workspace) -> new WorkspaceResponse(
                        workspace.getId(),
                        workspace.getName(),
                        workspace.getOwner().getId(),
                        workspace.getCreatedAt()
                )
        ).toList();

        return  responses;
    }

    public WorkspaceResponse getWorkspace(Long workSpaceId, Long ownerId){
        Workspace workspace = workspaceRepository.findByIdAndOwnerId(workSpaceId,ownerId)
                .orElseThrow(() -> new ResourceNotFoundException("Workspace not found"));

        return new WorkspaceResponse(
                workspace.getId(),
                workspace.getName(),
                workspace.getOwner().getId(),
                workspace.getCreatedAt()
        );
    }

    public WorkspaceResponse updateWorkspace(
            Long workspaceId, Long userId, WorkspaceRequest request){
        Workspace workspace = workspaceRepository.findByIdAndOwnerId(workspaceId,userId).orElseThrow(
                ()-> new ResourceNotFoundException("Workspace not found"));

        workspace.setName(request.getName());

        Workspace savedWorkspace = workspaceRepository.save(workspace);

        return new WorkspaceResponse(
                savedWorkspace.getId(),
                savedWorkspace.getName(),
                savedWorkspace.getOwner().getId(),
                savedWorkspace.getCreatedAt()
        );


    }

    public void deleteWorkspace(Long workspaceId, Long userId){
        Workspace workspace = workspaceRepository.findByIdAndOwnerId(workspaceId,userId).orElseThrow(
                ()-> new ResourceNotFoundException("Workspace not found"));

        workspaceRepository.delete(workspace);
    }

}
