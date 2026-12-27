package com.example.employeemanagementsystemmanytoonerelationship.mapper;

import com.example.employeemanagementsystemmanytoonerelationship.dto.DepartmentRequestDTO;
import com.example.employeemanagementsystemmanytoonerelationship.dto.DepartmentResponseDTO;
import com.example.employeemanagementsystemmanytoonerelationship.dto.DepartmentWithEmployeeDto;
import com.example.employeemanagementsystemmanytoonerelationship.dto.EmployeeSummaryDTO;
import com.example.employeemanagementsystemmanytoonerelationship.model.Department;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.*;

@Mapper(componentModel="Spring")
public interface DepartmentMapper {
    Department toEntity(DepartmentRequestDTO request);
    DepartmentResponseDTO toResponse(Department department);
    List<DepartmentResponseDTO> toResponseList(List<Department> department);
    void updateDepartment(DepartmentRequestDTO request,@MappingTarget Department department);
    @Mapping(source = "department.departmentId", target = "departmentId")
    @Mapping(source = "department.departmentName", target = "departmentName")
    @Mapping(source="employeeSummaryDTO",target="employees")
    DepartmentWithEmployeeDto toDepartmentEmployees(Department department, List<EmployeeSummaryDTO> employeeSummaryDTO);
}
