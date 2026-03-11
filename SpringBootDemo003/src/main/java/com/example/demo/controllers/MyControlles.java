package com.example.demo.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Employees;
import com.example.demo.services.EmployeeService;

@RestController

@CrossOrigin(origins = "http://localhost:4200")
public class MyControlles {

    @Autowired
    private EmployeeService service;

    @GetMapping("/employees")
    public List<Employees> getAllEmployee() {
        return  service.getAllEmployee();
    }

    @GetMapping("/employees/{id}")
    public Optional<Employees> getEmployeeByID(@PathVariable int id) {
        return service.getEmployeeById(id);
    }


    @PostMapping("/addEmployee")
    public Employees addEmployee(@RequestBody Employees employee) {
        return service.addEmployee(employee);
    }
    
    @PutMapping("/employees/{id}")
    public String updateEmployee(@PathVariable int id, @RequestBody Employees employee) {

        return service.updateEmployee(id, employee);
    }

 
    @DeleteMapping("/employees/{id}")
    public String deleteEmployee(@PathVariable int id) {
        
            return service.deleteEmployee(id);
        }
}


