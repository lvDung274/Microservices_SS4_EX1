package com.example.employeeservice.clients;

import com.example.employeeservice.models.dto.response.DepartmentRes;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "department-service",
        path = "/api/v1/departments"
)
public interface DepartmentClient {

    @GetMapping("/{id}")
    DepartmentRes findById(@PathVariable Long id);
}
