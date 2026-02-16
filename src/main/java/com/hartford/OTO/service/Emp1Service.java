package com.hartford.OTO.service;

import com.hartford.OTO.entity.Emp;
import com.hartford.OTO.entity.Project;
import com.hartford.OTO.repository.Emp1Repo;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class Emp1Service {
    private final Emp1Repo emp1Repo;

    public Emp1Service(Emp1Repo emp1Repo) {
        this.emp1Repo = emp1Repo;
    }





    @Transactional
    public Emp saveEmployee(Emp employee) {
        return emp1Repo.save(employee);
    }


    @Transactional
    public Emp getEmployeeById(Long id) {
        return emp1Repo.findById(id).orElse(null);
    }

}
