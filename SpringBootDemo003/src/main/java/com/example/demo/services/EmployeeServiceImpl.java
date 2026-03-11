package com.example.demo.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Employees;
import com.example.demo.repo.EmployeeRepo;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepo repo;

    @Override
    public List<Employees> getAllEmployee() {
        return repo.findAll();
    }

    @Override
    public Optional<Employees> getEmployeeById(int id) {
        return repo.findById(id);
    }

    @Override
    public Employees addEmployee(Employees employee) {
        return repo.save(employee);
    }

    @Override
    public String updateEmployee(int id, Employees employee) {
        Optional<Employees> optionalEmployee = repo.findById(id);

        if (optionalEmployee.isPresent()) {
            Employees e = optionalEmployee.get();

            e.setName(employee.getName());
            e.setAge(employee.getAge());
            e.setSalary(employee.getSalary());
            e.setDesig(employee.getDesig());

            repo.save(e);
            return "Employee updated successfully";
        }
        return "Employee not found";
    }

    @Override
    public String deleteEmployee(int id) {
        Optional<Employees> optionalEmployee = repo.findById(id);

        if (optionalEmployee.isPresent()) {
            repo.delete(optionalEmployee.get());
            return "Employee deleted successfully";
        }
        return "Employee not found";
    }
}
