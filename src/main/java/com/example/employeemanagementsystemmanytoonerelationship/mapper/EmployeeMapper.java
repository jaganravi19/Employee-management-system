package com.example.employeemanagementsystemmanytoonerelationship.mapper;

import com.example.employeemanagementsystemmanytoonerelationship.dto.DepartmentWithEmployeeDto;
import com.example.employeemanagementsystemmanytoonerelationship.dto.EmployeeRequestDTO;
import com.example.employeemanagementsystemmanytoonerelationship.dto.EmployeeResponseDTO;
import com.example.employeemanagementsystemmanytoonerelationship.dto.EmployeeSummaryDTO;
import com.example.employeemanagementsystemmanytoonerelationship.model.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(
        componentModel="Spring",
        uses= DepartmentMapper.class
)
public interface EmployeeMapper {
    Employee toEntity(EmployeeRequestDTO request);
    @Mapping(source="department",target="departmentResponseDTO")
    EmployeeResponseDTO toResponse(Employee employee);
    List<EmployeeResponseDTO> toResponseList(List<Employee> employee);
    void updateEmployee(EmployeeRequestDTO request,@MappingTarget Employee employee);
    EmployeeSummaryDTO toSummary(Employee employee);
    List<EmployeeSummaryDTO> toSummaryList(List<Employee> employee);
}
