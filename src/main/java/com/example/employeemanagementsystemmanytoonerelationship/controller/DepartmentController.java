package com.example.employeemanagementsystemmanytoonerelationship.controller;

import com.example.employeemanagementsystemmanytoonerelationship.dto.DepartmentRequestDTO;
import com.example.employeemanagementsystemmanytoonerelationship.dto.DepartmentResponseDTO;
import com.example.employeemanagementsystemmanytoonerelationship.dto.DepartmentWithEmployeeDto;
import com.example.employeemanagementsystemmanytoonerelationship.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/department")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    // Add Department
    @PostMapping
    public ResponseEntity<DepartmentResponseDTO> addDepartment(
            @Valid @RequestBody DepartmentRequestDTO request) {

        DepartmentResponseDTO response = departmentService.addDepartment(request);
        return ResponseEntity.ok(response);
    }

    // Get All Departments
    @GetMapping
    public ResponseEntity<List<DepartmentResponseDTO>> getAllDepartments() {

        List<DepartmentResponseDTO> response = departmentService.getDepartment();
        return ResponseEntity.ok(response);
    }

    // Get All Departments with Employees
    @GetMapping("/employees")
    public ResponseEntity<List<DepartmentWithEmployeeDto>> getAllDepartmentsWithEmployees() {

        List<DepartmentWithEmployeeDto> response =
                departmentService.getAllDepartmentsEmployees();

        return ResponseEntity.ok(response);
    }

    // Get Department By Id
    @GetMapping("/{id}")
    public ResponseEntity<DepartmentResponseDTO> getDepartmentById(
            @PathVariable int id) {

        DepartmentResponseDTO response =
                departmentService.getDepartmentById(id);

        return ResponseEntity.ok(response);
    }

    // Get Employees of Particular Department
    @GetMapping("/{id}/employees")
    public ResponseEntity<DepartmentWithEmployeeDto> getEmployeesByDepartment(
            @PathVariable int id) {

        DepartmentWithEmployeeDto response =
                departmentService.getEmployeeByDepartment(id);

        return ResponseEntity.ok(response);
    }

    // Update Department
    @PutMapping("/{id}")
    public ResponseEntity<DepartmentResponseDTO> updateDepartment(
            @Valid @RequestBody DepartmentRequestDTO request,
            @PathVariable int id) {

        DepartmentResponseDTO response =
                departmentService.updateDepartment(request, id);

        return ResponseEntity.ok(response);
    }

    // Delete Department
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDepartment(
            @PathVariable int id) {

        departmentService.deleteDepartment(id);

        return ResponseEntity.ok("Department deleted successfully");
    }
}