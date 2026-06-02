package project.bai2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import project.bai2.entity.Employee;

import java.util.List;

@RestController

public class EmployeeController {
    @GetMapping("/api/v1/employees")
    public List<Employee> getEmployees() {
        return List.of(
                new Employee(1L, "John Doe", 50000.0),
                new Employee(2L, "Jane Smith", 60000.0),
                new Employee(3L, "Bob Johnson", 55000.0)
        );
    }
}
