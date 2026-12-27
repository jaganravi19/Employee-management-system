package com.example.employeemanagementsystemmanytoonerelationship.service;

import com.example.employeemanagementsystemmanytoonerelationship.dto.*;
import com.example.employeemanagementsystemmanytoonerelationship.exception.DepartmentNotFoundException;
import com.example.employeemanagementsystemmanytoonerelationship.exception.EmployeeNotFoundException;
import com.example.employeemanagementsystemmanytoonerelationship.mapper.DepartmentMapper;
import com.example.employeemanagementsystemmanytoonerelationship.mapper.EmployeeMapper;
import com.example.employeemanagementsystemmanytoonerelationship.model.Department;
import com.example.employeemanagementsystemmanytoonerelationship.model.Employee;
import com.example.employeemanagementsystemmanytoonerelationship.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class DepartmentService {
    @Autowired
    private DepartmentMapper departmentMapper;
    @Autowired
    private DepartmentRepository departmentRepository;
    @Autowired
    private EmployeeMapper employeeMapper;

    public DepartmentResponseDTO addDepartment(DepartmentRequestDTO request)
    {
        Department department=departmentMapper.toEntity(request);
        Department SavedDepartment=departmentRepository.save(department);
        return departmentMapper.toResponse(SavedDepartment);
    }
    public List<DepartmentResponseDTO> getDepartment()
    {
        List<Department> department=departmentRepository.findAll();
        if(department.isEmpty())
        {
            throw new DepartmentNotFoundException("Department Table is Empty");
        }
        else {
            return departmentMapper.toResponseList(department);
        }
    }
    public List<DepartmentWithEmployeeDto> getAllDepartments()
    {
        List<Department> departments=departmentRepository.findAll();
        if(departments.isEmpty())
        {
            throw new DepartmentNotFoundException("Department Table is Empty");
        }
            List<DepartmentWithEmployeeDto> response=new ArrayList<>();
            for(Department department:departments)
            {
                List<Employee> employees=department.getEmployees();
                List<EmployeeSummaryDTO> summary=employeeMapper.toSummaryList(employees);
                DepartmentWithEmployeeDto dto=departmentMapper.toDepartmentEmployees(department,summary);
                response.add(dto);
            }
            return response;
    }
    //Get Departments and Employees suing join fetch
    public List<DepartmentWithEmployeeDto> getAllDepartmentsEmployees()
    {
        List<Department> departments=departmentRepository.findDepartments();
        List<DepartmentWithEmployeeDto> response=new ArrayList<>();
        for(Department department:departments)
        {
            List<Employee> employees=department.getEmployees();
            List<EmployeeSummaryDTO> Summary=employeeMapper.toSummaryList(employees);
            DepartmentWithEmployeeDto dto=departmentMapper.toDepartmentEmployees(department,Summary);
            response.add(dto);
        }
        return response;

    }

    public DepartmentResponseDTO getDepartmentById(int id)
    {
        Department department=departmentRepository.findById(id)
                .orElseThrow(()->new DepartmentNotFoundException("Department Not Found In This Id"));
        return departmentMapper.toResponse(department);
    }
    public DepartmentWithEmployeeDto getEmployeeByDepartment(int departmentId)
    {
        Department department=departmentRepository.findById(departmentId)
                .orElseThrow(()-> new DepartmentNotFoundException("The department is not Exists"));
        List<Employee> employees = department.getEmployees();
        List<EmployeeSummaryDTO> employeeSummaryDTO=employeeMapper.toSummaryList(employees);
        return departmentMapper.toDepartmentEmployees(department,employeeSummaryDTO);
    }
    public DepartmentResponseDTO updateDepartment(DepartmentRequestDTO request,int id)
    {
        Department department=departmentRepository.findById(id)
                .orElseThrow(()->new DepartmentNotFoundException("Department Not Found Exception"));
        departmentMapper.updateDepartment(request,department);
        Department UpdateDepartment=departmentRepository.save(department);
        return departmentMapper.toResponse(UpdateDepartment);

    }
    public void deleteDepartment(int id)
    {
        Department department=departmentRepository.findById(id)
                .orElseThrow(()->new DepartmentNotFoundException("Department Not Found In This Id"));
        departmentRepository.deleteById(id);
    }
}
