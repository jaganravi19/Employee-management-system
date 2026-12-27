package com.example.employeemanagementsystemmanytoonerelationship.controller;


import com.example.employeemanagementsystemmanytoonerelationship.dto.EmployeeRequestDTO;
import com.example.employeemanagementsystemmanytoonerelationship.dto.EmployeeResponseDTO;
import com.example.employeemanagementsystemmanytoonerelationship.service.EmployeeService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/employee")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/AddEmployee")
    public ResponseEntity<EmployeeResponseDTO> addEmployee(@Valid @RequestBody EmployeeRequestDTO request)
    {
        EmployeeResponseDTO response=employeeService.addEmployees(request);
        return ResponseEntity.ok().body(response);
    }

    //pagination
    @GetMapping("/employees")
    public ResponseEntity<Page<EmployeeResponseDTO>> getEmployees(@RequestParam int page, @RequestParam int size,@RequestParam String sort,@RequestParam String direction)
    {
        return ResponseEntity.ok(employeeService.getEmployeesPagination(page,size,sort,direction));
    }
    //Derived Methods
    @GetMapping("/employee")
    public ResponseEntity<List<EmployeeResponseDTO>> getEmployeeByEmployeeName(@RequestParam String employeename)
    {
        List<EmployeeResponseDTO> response=employeeService.getEmployeesByEmployeeName(employeename);
        return ResponseEntity.ok().body(response);
    }

    @GetMapping("/GetEmployees")
    public ResponseEntity<List<EmployeeResponseDTO>> getAllEmployee()
    {
        List<EmployeeResponseDTO> response=employeeService.getEmployee();
        return ResponseEntity.ok().body(response);
    }
    @GetMapping("/GetEmployee/{id}")
    public ResponseEntity<EmployeeResponseDTO> getEmployeetById(@PathVariable int id)
    {
        EmployeeResponseDTO response=employeeService.getEmployeeById(id);
        return ResponseEntity.ok().body(response);
    }
    @PutMapping("/updateEmployee/{id}")
    public ResponseEntity<EmployeeResponseDTO> updateEmployee(@Valid @RequestBody EmployeeRequestDTO request,@PathVariable int id)
    {
        EmployeeResponseDTO response=employeeService.updateEmployee(request,id);
        return ResponseEntity.ok().body(response);
    }
    @DeleteMapping("/deleteEmployee/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable int id)
    {
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok().body("Employee delete Successfully");
    }
}
