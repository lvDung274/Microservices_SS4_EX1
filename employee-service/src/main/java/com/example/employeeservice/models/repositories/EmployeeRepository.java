package com.example.employeeservice.models.repositories;

import com.example.employeeservice.models.entities.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee,Long> {
}
