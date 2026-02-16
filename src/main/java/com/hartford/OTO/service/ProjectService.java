package com.hartford.OTO.service;

import com.hartford.OTO.entity.Project;
import com.hartford.OTO.repository.ProjectRepo;
import org.springframework.stereotype.Service;

@Service
public class ProjectService {

    private final ProjectRepo projectRepo;
    public ProjectService(ProjectRepo projectRepo) {
        this.projectRepo = projectRepo;
    }
    public void saveProject(com.hartford.OTO.entity.Project project) {
        projectRepo.save(project);
    }


}
