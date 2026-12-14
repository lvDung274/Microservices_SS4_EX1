package com.example.employeeservice.models.dto.response;

public record DepartmentRes(
        Long id,
        String name,
        String description,
        Integer capacity
) {
}
