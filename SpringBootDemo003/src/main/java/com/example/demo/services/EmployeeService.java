package com.example.demo.services;

import java.util.List;
import java.util.Optional;

import com.example.demo.model.Employees;

public interface EmployeeService {

	
    List<Employees> getAllEmployee();

    Optional<Employees> getEmployeeById(int id);

    Employees addEmployee(Employees employee);

    String updateEmployee(int id, Employees employee);

    String deleteEmployee(int id);
}
