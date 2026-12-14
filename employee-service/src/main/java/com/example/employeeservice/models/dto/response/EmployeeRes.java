package com.example.employeeservice.models.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;

public record EmployeeRes(
        Long id,
        String name,
        @JsonFormat(pattern = "dd/MM/yyyy")
        LocalDate dateOfBirth,
        DepartmentRes department
) {
}
