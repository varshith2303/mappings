package com.hartford.OTO.repository;

import com.hartford.OTO.entity.Emp;
import com.hartford.OTO.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepo extends JpaRepository<Employee,Long> {

}
