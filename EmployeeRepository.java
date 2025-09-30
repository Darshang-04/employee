package com.example.management.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.management.Entity.Employee;
import com.example.management.DTO.*;;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    @Query(value = "SELECT * FROM master_dept;", nativeQuery = true)
    List<EmployeeDepartment> findAllDepartment();

    @Query(value = "SELECT e.id, e.name, d.name as department, m.name as manager, e.salary FROM employees as e JOIN employees as m ON e.manager_id = m.id LEFT JOIN master_dept as d ON e.dept_id = d.id;\r\n" + //
                "", nativeQuery = true)
    List<Employee> getTableDetails();


    @Query(value = "SELECT id, name FROM employees;", nativeQuery = true)
    List<ManagerDTO> findAllManager();

    @Query(value = "SELECT * FROM master_dept", nativeQuery = true)
    List<EmployeeDepartment> findAlldepartment();

}

