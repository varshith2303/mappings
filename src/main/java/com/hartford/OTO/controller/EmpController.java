package com.hartford.OTO.controller;

import com.hartford.OTO.dto.EmployeeDto;
import com.hartford.OTO.entity.Employee;
import com.hartford.OTO.service.EmpService;
import jakarta.persistence.GeneratedValue;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/emp")
public class EmpController {
    private final EmpService empService;

    public EmpController(EmpService empService) {
        this.empService = empService;
    }

    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee){
        return empService.createEmployee(employee);
    }

    @GetMapping( "/{id}")
    public EmployeeDto getEmployeeById(@PathVariable Long  id){
        return empService.getEmployeeById(id);
    }

    @GetMapping
    public java.util.List<Employee> getAllEmployees(){
        return empService.getAllEmployees();
    }

}
