package com.example.task.manager.service;

import com.example.task.manager.dto.project.CreateProjectRequest;
import com.example.task.manager.dto.project.UpdateProjectRequest;
import com.example.task.manager.entity.Project;
import com.example.task.manager.repository.ProjectRepository;
import org.springframework.stereotype.Service;

@Service
public class ProjectService {
    private final ProjectRepository projectRepository;
    public ProjectService(ProjectRepository projectRepository){
        this.projectRepository=projectRepository;
    }
    public Project createProject(CreateProjectRequest request){
        Project project=new Project();
        project.setName(request.getName());
        project.setDescription(request.getDescription());
        return projectRepository.save(project);
    }
    public Project getProjectById(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found"));
    }
    public Project updateProject(Long id, UpdateProjectRequest request) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found"));
        project.setName(request.getName());
        project.setDescription(request.getDescription());
        return projectRepository.save(project);
    }
    public void deleteProject(Long id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found"));
        projectRepository.delete(project);
    }
}
