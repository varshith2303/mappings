package com.hartford.OTO.controller;

import com.hartford.OTO.entity.Emp;
import com.hartford.OTO.service.Emp1Service;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/emp1")
public class Emp1Controller {
 private final Emp1Service  emp1Service;

    public Emp1Controller(Emp1Service emp1Service) {
        this.emp1Service = emp1Service;
    }
    @PostMapping("/save")
    public ResponseEntity<Emp> saveEmployee(@RequestBody Emp employee) {
        emp1Service.saveEmployee(employee);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Emp> getEmployeeById(@PathVariable Long id) {
        Emp employee = emp1Service.getEmployeeById(id);
        if (employee != null) {
            return new ResponseEntity<>(employee, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
