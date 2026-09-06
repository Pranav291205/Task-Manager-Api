package com.example.task.manager.controller;

import com.example.task.manager.dto.project.CreateProjectRequest;
import com.example.task.manager.dto.project.UpdateProjectRequest;
import com.example.task.manager.entity.Project;
import com.example.task.manager.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {
    private final ProjectService projectService;
    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }
    @PostMapping
    public ResponseEntity<Project> createProject(
            @Valid @RequestBody CreateProjectRequest request) {
        return ResponseEntity.ok(
                projectService.createProject(request)
        );
    }
    @GetMapping("/{id}")
    public ResponseEntity<Project> getProject(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                projectService.getProjectById(id)
        );
    }
    @PutMapping("/{id}")
    public ResponseEntity<Project> updateProject(
            @PathVariable Long id,
            @Valid @RequestBody UpdateProjectRequest request) {
        return ResponseEntity.ok(
                projectService.updateProject(id, request)
        );
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProject(
            @PathVariable Long id) {
        projectService.deleteProject(id);
        return ResponseEntity.ok("Project deleted successfully");
    }
}
