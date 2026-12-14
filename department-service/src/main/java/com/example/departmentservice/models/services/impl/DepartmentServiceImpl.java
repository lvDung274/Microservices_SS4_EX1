package com.example.departmentservice.models.services.impl;

import com.example.departmentservice.exceptions.DepartmentNotFoundException;
import com.example.departmentservice.models.entities.Department;
import com.example.departmentservice.models.repositories.DepartmentRepository;
import com.example.departmentservice.models.services.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {
    private final DepartmentRepository departmentRepository;

    @Override
    public List<Department> getAllDepartments() {

        return departmentRepository.findAll();
    }

    @Override
    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id).orElseThrow(()->new DepartmentNotFoundException("Department with id "+id+" not found"));
    }
}
