package com.example.management.Controllers;

import com.example.management.DTO.EmployeeDTO;
import com.example.management.DTO.EmployeeDepartment;
import com.example.management.Entity.Employee;
import com.example.management.Repository.EmployeeRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private final EmployeeRepository empRepo;

    @Autowired
    public EmployeeController(EmployeeRepository empRepo) {
        this.empRepo = empRepo;
    }

    // GET all employees
    @GetMapping
    public List<Employee> getAllEmployees() {
        return empRepo.findAll();
    }

    // POST a new employee
    @PostMapping("/add")
    public Employee addEmployee(@RequestBody Employee emp) {
        return empRepo.save(emp);
    }

    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Integer id) {
        return empRepo.findById(id).orElseThrow(()-> new RuntimeException("Employee not found: "+ id));
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Integer id){
        empRepo.deleteById(id);
        return "Employee " +id+ " has been removed successfully!";
    }

    @PutMapping("/update/{id}")
    public Employee updateEmployee(@PathVariable Integer id, @RequestBody Employee emp) {
        Employee existingEmployee = empRepo.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"Employee not found"));

        existingEmployee.setName(emp.getName());
        existingEmployee.setDeptId(emp.getDeptId());
        existingEmployee.setManagerId(emp.getManagerId());
        existingEmployee.setSalary(emp.getSalary());
        
        return empRepo.save(existingEmployee);
        
    }

    @GetMapping("/department")
    public List<EmployeeDepartment> getAllDepartment() {
        return empRepo.findAllDepartment();
    }
    
    
}
