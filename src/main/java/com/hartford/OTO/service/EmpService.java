package com.hartford.OTO.service;

import com.hartford.OTO.dto.EmployeeDto;
import com.hartford.OTO.dto.PolicyDto;
import com.hartford.OTO.entity.Employee;
import com.hartford.OTO.entity.Policy;
import com.hartford.OTO.repository.Emp1Repo;
import com.hartford.OTO.repository.EmployeeRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpService {
    private final EmployeeRepo empRepo;

     public EmpService(EmployeeRepo empRepo) {
        this.empRepo = empRepo;
    }
    public Employee createEmployee(Employee employee){
       /* employee.setId(null);
        if(employee.getPolicy() != null){
            employee.getPolicy().setId(null);
        }*/
        for(Policy p:employee.getPolicy()) {
            p.setEmployee(employee);
        }
        return empRepo.save(employee);
    }

    public EmployeeDto getEmployeeById(Long id)
    {
            Employee emp=empRepo.findById(id).orElseThrow(()-> new RuntimeException("Employee not found with id: "+id));
            EmployeeDto empDto=new EmployeeDto();
            empDto.setId(emp.getId());
            empDto.setName(emp.getName());
            empDto.setLocation(emp.getLocation());

            List<PolicyDto> policyDos=emp.getPolicy().stream().map(policy -> {
                PolicyDto policyDto=new PolicyDto();
                policyDto.setId(policy.getId());
                policyDto.setPolicyType(policy.getPolicyType());
                policyDto.setPremium(policy.getPremium());
                return policyDto;
            }).toList();
        empDto.setPolicy(policyDos);
        return empDto;
    }

    public List<Employee> getAllEmployees(){
        return empRepo.findAll();
    }
}
