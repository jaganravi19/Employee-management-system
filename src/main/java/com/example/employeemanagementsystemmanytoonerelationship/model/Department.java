package com.example.employeemanagementsystemmanytoonerelationship.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Department {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private int departmentId;
    @NotBlank(message="Name Field should not be Blank")
    private String departmentName;
    @OneToMany(
            mappedBy ="department"
    )
    private List<Employee> employees;
}
