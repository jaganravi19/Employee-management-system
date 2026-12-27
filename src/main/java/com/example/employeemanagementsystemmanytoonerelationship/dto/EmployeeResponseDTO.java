package com.example.employeemanagementsystemmanytoonerelationship.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeResponseDTO {
    private int employeeId;
    private String employeeName;
    private String email;
    private int salary;
    private int experience;
    private DepartmentResponseDTO departmentResponseDTO;
}
