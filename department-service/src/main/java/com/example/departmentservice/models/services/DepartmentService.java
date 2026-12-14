package com.example.departmentservice.models.services;

import com.example.departmentservice.models.entities.Department;

import java.util.List;

public interface DepartmentService {
    //Lấy danh sách phòng ban
    List<Department> getAllDepartments();

    //Lấy phòng ban theo id
    Department getDepartmentById(Long id);
}
