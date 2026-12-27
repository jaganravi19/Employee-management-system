package com.example.employeemanagementsystemmanytoonerelationship.exception;

public class DepartmentNotFoundException extends RuntimeException{
    public DepartmentNotFoundException(String message)
    {
        super(message);
    }
}
