package com.example.employeemanagementsystemmanytoonerelationship.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int employeeId;
    @NotBlank(message = "Name Field should Not be blank")
    private String employeeName;
    @NotBlank(message = "Email field Should not be empty")
    private String email;
    @Positive
    private int salary;
    @Min(0)
    @Max(5)
    private int experience;
    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;
}

