package com.test.query.service;

import com.test.query.dto.ProjectRequestDTO;
import com.test.query.dto.ProjectResponseDTO;
import com.test.query.entity.Project;
import com.test.query.exception.ResourceNotFoundException;
import com.test.query.repository.ProjectRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProjectService {
    @Autowired
    private ProjectRepo projectRepo;

    public List<ProjectResponseDTO> getAllProjects() {
        List<Project> projects = projectRepo.findAll();
        return projects.stream().map(this::toResponse).collect(Collectors.toUnmodifiableList());
    }

    public ProjectResponseDTO getProjectById(Long id) {
        Project project = projectRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Project not found"));

        return toResponse(project);
    }

    public ProjectResponseDTO createProject(ProjectRequestDTO request){
        Project project = new Project();
        project.setProjectName(request.projectName());

        Project saved = projectRepo.save(project);
        return toResponse(saved);
    }

    public ProjectResponseDTO updateProject(Long id, ProjectRequestDTO request) {
        Project project = projectRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Project isn't found"));
        project.setProjectName(request.projectName());

        Project updated = projectRepo.save(project);
        return toResponse(updated);
    }

    public void deleteProject(Long id) {
        Project project = projectRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Project isn't found"));
        projectRepo.delete(project);
    }

    private ProjectResponseDTO toResponse(Project project) {
        return new ProjectResponseDTO(project.getProjectName());
    }
}
