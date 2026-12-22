package com.pm.hookflow.workspace;

import com.pm.hookflow.workspace.dto.WorkspaceRequest;
import com.pm.hookflow.workspace.dto.WorkspaceResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/workspaces")
@SecurityRequirement(name = "bearerAuth")
public class WorkspaceController {

    private final WorkspaceService workspaceService;

    public WorkspaceController(WorkspaceService workspaceService) {
        this.workspaceService = workspaceService;
    }

    @PostMapping
    public WorkspaceResponse createWorkspace(
            @Valid @RequestBody WorkspaceRequest workspaceRequest,
            Authentication authentication){
        Long userId = (Long) authentication.getPrincipal();

        return workspaceService.createWorkspace(workspaceRequest,userId);
    }

    @GetMapping
    public List<WorkspaceResponse> getWorkspace(Authentication authentication){
        Long userId = (Long) authentication.getPrincipal();
        return workspaceService.getWorkspaces(userId);
    }

    @GetMapping("/{id}")
    public WorkspaceResponse getWorkspace(Authentication authentication, @PathVariable Long id){
        Long userId = (Long) authentication.getPrincipal();
        return workspaceService.getWorkspace(id,userId);
    }

    @PutMapping("/{id}")
    public WorkspaceResponse updateWorkspace(
            Authentication authentication, @PathVariable Long id,
            @Valid @RequestBody WorkspaceRequest request
    ){
        Long userId = (Long) authentication.getPrincipal();

        return workspaceService.updateWorkspace(id,userId,request);
    }


    @DeleteMapping("/{id}")
    public void deleteWorkspace(Authentication authentication, @PathVariable Long id){
        Long userId = (Long) authentication.getPrincipal();
        workspaceService.deleteWorkspace(id,userId);
    }

}
