package com.example.employeemanagementsystemmanytoonerelationship.service;

import com.example.employeemanagementsystemmanytoonerelationship.dto.EmployeeRequestDTO;
import com.example.employeemanagementsystemmanytoonerelationship.dto.EmployeeResponseDTO;
import com.example.employeemanagementsystemmanytoonerelationship.exception.DepartmentNotFoundException;
import com.example.employeemanagementsystemmanytoonerelationship.exception.EmployeeNotFoundException;
import com.example.employeemanagementsystemmanytoonerelationship.mapper.EmployeeMapper;
import com.example.employeemanagementsystemmanytoonerelationship.model.Department;
import com.example.employeemanagementsystemmanytoonerelationship.model.Employee;
import com.example.employeemanagementsystemmanytoonerelationship.repository.DepartmentRepository;
import com.example.employeemanagementsystemmanytoonerelationship.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private EmployeeMapper employeeMapper;
    @Autowired
    private DepartmentRepository departmentRepository;

    public EmployeeResponseDTO addEmployees(EmployeeRequestDTO request)
    {
        Department department=departmentRepository.findById(request.getDepartmentId())
                .orElseThrow(()->new DepartmentNotFoundException("Department Not Found Exception"));
        Employee employee=employeeMapper.toEntity(request);
        employee.setDepartment(department);
        Employee SavedEmployee=employeeRepository.save(employee);
        return employeeMapper.toResponse(SavedEmployee);
    }
    //Derived Methods
    public List<EmployeeResponseDTO> getEmployeesByEmployeeName(String employeename)
    {
        List<Employee> employee=employeeRepository.findByEmployeeName(employeename);
        if(employee.isEmpty())
        {
            throw new EmployeeNotFoundException("Employee is not found under the entered name");
        }
        else {
            return employeeMapper.toResponseList(employee);
        }
    }
    //Paination
    public Page<EmployeeResponseDTO> getEmployeesPagination(int page,int size,String sort,String direction)
    {
        Sort sortObject;

        if (direction.equalsIgnoreCase("desc")) {
            sortObject = Sort.by(sort).descending();
        } else {
            sortObject = Sort.by(sort).ascending();
        }
        Pageable pageable= PageRequest.of(page,size,sortObject);
        Page<Employee> employees=employeeRepository.findAll(pageable);
        if(employees.isEmpty())
        {
            throw new EmployeeNotFoundException("No employees found for the requested page.");
        }

           return employees.map(employeeMapper::toResponse);
    }

    public List<EmployeeResponseDTO> getEmployee()
    {
        List<Employee> employee=employeeRepository.findAll();
        if(employee.isEmpty())
        {
            throw new EmployeeNotFoundException("Employee Table is Empty");
        }
        else {
            return employeeMapper.toResponseList(employee);
        }
    }
    public EmployeeResponseDTO getEmployeeById(int id)
    {
        Employee employee=employeeRepository.findById(id)
                .orElseThrow(()->new EmployeeNotFoundException("Employee Not Found In This Id"));
        return employeeMapper.toResponse(employee);
    }
    public EmployeeResponseDTO updateEmployee(EmployeeRequestDTO request,int id)
    {
        Employee employee=employeeRepository.findById(id)
                .orElseThrow(()->new EmployeeNotFoundException("Employee Not Found In This Id"));
        Department department=departmentRepository.findById(request.getDepartmentId())
                .orElseThrow(()->new DepartmentNotFoundException("Department Not Found Exception"));
        employeeMapper.updateEmployee(request,employee);
        employee.setDepartment(department);
        Employee UpdateEmployee=employeeRepository.save(employee);
        return employeeMapper.toResponse(UpdateEmployee);

    }
    public void deleteEmployee(int id)
    {
        Employee employee=employeeRepository.findById(id)
                .orElseThrow(()->new EmployeeNotFoundException("Employee Not Found In This Id"));
        employeeRepository.deleteById(id);
    }
}
