package com.example.employeemanagementsystemmanytoonerelationship.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeDepartmentDTO {
    private String employeeName;
    private String departmentName;

}
