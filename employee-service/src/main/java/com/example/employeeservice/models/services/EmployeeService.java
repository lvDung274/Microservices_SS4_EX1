package com.example.employeeservice.models.services;

import com.example.employeeservice.models.dto.req.EmployeeReq;
import com.example.employeeservice.models.dto.response.EmployeeRes;

import java.util.List;

public interface EmployeeService {
    List<EmployeeRes> findAll();
    EmployeeRes addNewEmployee(EmployeeReq req);
}
