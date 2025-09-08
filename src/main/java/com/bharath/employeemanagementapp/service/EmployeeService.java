package com.bharath.employeemanagementapp.service;

import com.bharath.employeemanagementapp.model.Employee;
import org.springframework.data.domain.Page;

import java.util.List;


public interface EmployeeService {
    //read
    List<Employee> getAllEmployees();
    //create
    void saveEmployee(Employee employee);
    //update
    Employee getEmployeeById(Long id);
    //delete
    void deleteEmployeeById(Long id);
    //pagination
    Page<Employee> findPaginated(int pageNo, int pageSize, String sortField, String sortDirection);

}
