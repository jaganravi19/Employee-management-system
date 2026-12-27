package com.example.employeemanagementsystemmanytoonerelationship.repository;

import com.example.employeemanagementsystemmanytoonerelationship.dto.EmployeeDepartmentDTO;
import com.example.employeemanagementsystemmanytoonerelationship.model.Department;
import com.example.employeemanagementsystemmanytoonerelationship.model.Employee;
import com.example.employeemanagementsystemmanytoonerelationship.projection.EmployeeDepartmentProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DepartmentRepository extends JpaRepository<Department,Integer> {
    //    @Query("""
//        SELECT DISTINCT d FROM Department d JOIN FETCH d.employees
//""")
//    List<Department> findDepartments();
//    @Query("""
//        SELECT DISTINCT d FROM Department d LEFT JOIN FETCH d.employees
//""")
//    List<Department> findAllDepartments();
    //Derived Methods
    public List<Department> findByDepartmentName(String DepartmentName);

    public List<Department> findByDepartmentNameStartingWith(String DepartmentName);

    public List<Department> findByDepartmentNameEndingWith(String DepartmentName);

    public List<Department> findByDepartmentNameContaining(String DepartmentName);

    public Optional<Department> findByDepartmentId(int departmentId);


    //JPQL
    @Query("Select d from Department d where d.departmentName=:departmentName")
    public Optional<Department> findByDepartment(@Param("departmentName") String DepartmentName);

    @Query("""
            Select distinct d from Department d join d.employees e
            where e.experience >=:experience 
""")
    public List<Department> findByDepartment(@Param("experience") int experience);

    @Query("""
    Select distinct d from Department d Join d.employees e
    where e.salary>:salary
""")
    public List<Department> findDepartmentsByEmployeeSalary(@Param("salary") double salary);
    @Query("""
        Select  new com.example.employeemanagementsystemmanytoonerelationship.dto.EmployeeDepartmentDTO(
         e.employeeName,
            d.departmentName
        )
        From Department d
        join d.employees e
""")

    public List<EmployeeDepartmentDTO> findDepartmentEmployees();


    //NativeSql
    @Query(
            value="Select * from department d join employee e on e.department_id=d.department_id where e.salary>:salary",
            nativeQuery=true
    )
    List<Department> findDepartmentByEmployees(@Param("salary") double salary);


    @Query(
            value= """
            Select 
            e.employeeName AS employeeName,
            d.departmentName AS departmentName
            from department d join employee e on e.department_id=d.department_id
""",
            nativeQuery=true
    )
    List<EmployeeDepartmentProjection> findDepartmentAndEmployeeName();






}