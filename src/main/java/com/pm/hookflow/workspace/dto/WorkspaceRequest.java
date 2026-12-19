package com.pm.hookflow.workspace.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class WorkspaceRequest {

    @NotBlank(message = "Workspace name is required")
    @Size(min = 3,max = 50,message = "Workspace name must be between 3 and 50 characters")
    private String name;

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

}
