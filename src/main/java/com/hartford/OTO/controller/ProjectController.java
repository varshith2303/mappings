package com.hartford.OTO.controller;

import com.hartford.OTO.entity.Project;
import com.hartford.OTO.service.ProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/projects")

public class ProjectController {
    private final ProjectService projectservice;

    public ProjectController(ProjectService projectservice) {
        this.projectservice = projectservice;
    }
    @PostMapping("/save")
    public ResponseEntity<Project> saveEmployee(@RequestBody Project project) {
        projectservice.saveProject(project);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }
}
