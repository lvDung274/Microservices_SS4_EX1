package com.example.employeeservice.models.dto.req;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;

import java.time.LocalDate;

public record EmployeeReq(
        @NotBlank(message = "Name must be not empty")
        String name,

        @NotNull(message = "Date Of Birth must be not empty")
        @Past(message = "Date Of Birth must be less now")
        @JsonFormat(pattern = "dd/MM/yyyy")
        LocalDate dateOfBirth,

        Long departmentId
) {
}
