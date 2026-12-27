package com.example.employeemanagementsystemmanytoonerelationship.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeRequestDTO {
    @NotBlank
    private String employeeName;
    @NotBlank
    private String email;
    @Positive
    private int salary;
    @Min(0)
    @Max(5)
    private int experience;
    @NotNull
    private int departmentId;
}
