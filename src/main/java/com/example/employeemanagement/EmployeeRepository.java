
package com.example.employeemanagement;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, String> {

    // Get all employees
    // Find employee by ID
    // Add or update employee
    // Delete employee by ID

}
