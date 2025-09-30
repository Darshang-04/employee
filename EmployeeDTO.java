package com.example.management.DTO;

import com.example.management.Entity.Employee;

public class EmployeeDTO {
    private Integer id;
    private String name;
    private String dept;
    private String manager;
    private Integer salary;

    public EmployeeDTO(){}

    public Integer getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }

    public String getDept() {
        return dept;
    }

    public String getManager() {
        return manager;
    }

    public Integer getSalary() {
        return salary;
    }

    
}
