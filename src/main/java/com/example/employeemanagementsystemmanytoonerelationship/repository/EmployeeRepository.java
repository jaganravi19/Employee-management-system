package com.example.employeemanagementsystemmanytoonerelationship.repository;

import com.example.employeemanagementsystemmanytoonerelationship.dto.EmployeeDepartmentDTO;
import com.example.employeemanagementsystemmanytoonerelationship.model.Employee;
import com.example.employeemanagementsystemmanytoonerelationship.projection.EmployeeDepartmentProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Integer> {
    public List<Employee> findByEmployeeName(String employeename);
    public List<Employee> findBySalaryeGreaterThan(double salary);

    //JPQL
    @Query(" Select e from Employee e where e.employeeName =:employeeName")
    public List<Employee> findEmployeeByName(@Param("employeeName") String employeeName);
    @Query("Select e from Employee e where e.salary >:salary")
    public List<Employee> findEmployeeBySalary(@Param("salary") int salary);
    @Query("Select e from Employee e where e.salary Between :minsalary And :maxsalary ")
    public List<Employee> findEmployeeBySalary(@Param("minsalary") int minsalary,@Param("maxsalary") int maxsalary);
    @Query("Select e from Employee e where e.department.departmentName=:departmentName")
    public List<Employee> findEmployeeNyDepartment(@Param("departmentName")String departmentName);
    @Query("Select e from Employee e where e.salary > :salary and e.department.departmentName=:departmentName")
    public List<Employee> findEmployee(@Param("salary")double salary,@Param("departmentName") String departmentName);
    @Query("Select e from Employee e where e.department.departmentName=:departmentName order by e.salary desc")
    public List<Employee> findEmployeeByDepartment(@Param("departmentName")String departmentName);
    @Query("Select e from Employee e where e.employeeName Like concat('%',:employeeName,'%')")
    public List<Employee> findEmployeeByNameLike(@Param("employeeName")String employeeName);
    @Query("Select e from Employee e where e.employeeName Like concat(:employeeName,'%')")
    public List<Employee> findEmployee(@Param("employeeName")String employeeName );
    @Query("Select e from Employee e where e.employeeName Like concat('%',:employeeName)")
    public List<Employee> findEmployeeByNameEnds(@Param("employeeName")String employeeName );
    @Query("Select count(e.employeeId) from Employee e where e.department.departmentName=:departmentName")
    public long countEmployeesByDepartment(
            @Param("departmentName") String departmentName);
    @Query("Select Avg(e.salary) from Employee e where e.department.departmentName=:departmentName")
    public double AvgEmployeesSalary(
            @Param("departmentName") String departmentName);
    @Query("Select Min(e.salary) from Employee e where e.department.departmentName=:departmentName")
    public double getMinEmployeesSalary(
            @Param("departmentName") String departmentName);
    @Query("Select Max(e.salary) from Employee e where e.department.departmentName=:departmentName")
    public double getMaxEmployeesSalary(
            @Param("departmentName") String departmentName);
    @Query("Select Sum(e.salary) from Employee e where e.department.departmentName=:departmentName")
    public double getTotalEmployeesSalary(
            @Param("departmentName") String departmentName);
    @Query("""
            SELECT new com.example.employeemanagementsystemmanytoonerelationship.dto.EmployeeDepartmentDTO(
                e.employeeName,
                d.departmentName
            )
            FROM Employee e
            JOIN e.department d
""")
    public List<EmployeeDepartmentDTO> findEmployeesByDepartment();
    //Native Sql
    @Query(
            value="Select * from employee e where e.employee_name=:employeeName",
            nativeQuery = true
    )
    public List<Employee> findEmployeeByNameNative(
            @Param("employeeName") String employeeName);

    @Query(
            value = "Select * from employee e join department d on e.department_id=d.department_id where d.department_name=:departmentName",
            nativeQuery = true
    )
    public List<Employee> findEmployeesByDepartment(
            @Param("departmentName") String departmentName);
    @Query(value = """
SELECT
    e.employee_name AS employeeName,
    d.department_name AS departmentName
FROM employee e
JOIN department d
ON e.department_id = d.department_id
""", nativeQuery = true)
    List<EmployeeDepartmentProjection> findEmployeeDepartment();
}
