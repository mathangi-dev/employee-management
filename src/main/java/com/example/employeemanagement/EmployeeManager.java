
package com.example.employeemanagement;

import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class EmployeeManager {

    private final EmployeeRepository employeeRepository;

    public EmployeeManager(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // Get all employees
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // Get employee by ID
    public Employee getEmployeeById(String employeeId) {
        return employeeRepository.findById(employeeId).orElse(null);
    }

    // Add employee
    public Employee addEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    // Update employee
    public Employee updateEmployee(String employeeId, Employee updatedEmployee) {

        Employee existingEmployee = getEmployeeById(employeeId);

        if (existingEmployee != null) {
            existingEmployee.setFirst_name(updatedEmployee.getFirst_name());
            existingEmployee.setLast_name(updatedEmployee.getLast_name());
            existingEmployee.setEmail(updatedEmployee.getEmail());
            existingEmployee.setTitle(updatedEmployee.getTitle());

            return employeeRepository.save(existingEmployee);
        }

        return null;
    }

    // Delete employee
    public boolean deleteEmployee(String employeeId) {

        if (employeeRepository.existsById(employeeId)) {
            employeeRepository.deleteById(employeeId);
            return true;
        }

        return false;
    }
}
