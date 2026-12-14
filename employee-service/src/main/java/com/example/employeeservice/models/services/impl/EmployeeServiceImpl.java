package com.example.employeeservice.models.services.impl;

import com.example.employeeservice.clients.DepartmentClient;
import com.example.employeeservice.models.dto.req.EmployeeReq;
import com.example.employeeservice.models.dto.response.DepartmentRes;
import com.example.employeeservice.models.dto.response.EmployeeRes;
import com.example.employeeservice.models.entities.Employee;
import com.example.employeeservice.models.repositories.EmployeeRepository;
import com.example.employeeservice.models.services.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final DepartmentClient departmentClient;

    @Override
    public List<EmployeeRes> findAll() {
        return employeeRepository.findAll().stream()
                .map(employee -> {
                    DepartmentRes department = employee.getDepartmentId() != null
                            ? departmentClient.findById(employee.getDepartmentId())
                            : null;
                    return toEmployeeRes(employee, department);
                })
                .toList();
    }

    @Override
    public EmployeeRes addNewEmployee(EmployeeReq req) {
        DepartmentRes department = req.departmentId() != null
                ? departmentClient.findById(req.departmentId())
                : null;

        Employee employee = Employee.builder()
                .name(req.name())
                .dateOfBirth(req.dateOfBirth())
                .departmentId(req.departmentId())
                .build();

        Employee saved = employeeRepository.save(employee);
        return toEmployeeRes(saved, department);
    }

    private EmployeeRes toEmployeeRes(Employee employee, DepartmentRes department) {
        return new EmployeeRes(
                employee.getId(),
                employee.getName(),
                employee.getDateOfBirth(),
                department
        );
    }
}
