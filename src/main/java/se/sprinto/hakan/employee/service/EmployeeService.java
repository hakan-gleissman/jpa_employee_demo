package se.sprinto.hakan.employee.service;

import org.springframework.stereotype.Service;
import se.sprinto.hakan.employee.EmployeeRepository;
import se.sprinto.hakan.employee.model.Employee;

import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<Employee> getAll() {
        return employeeRepository.findAll();
    }

    public Employee addEmployee(Employee employee) {
        boolean exists = employeeRepository.existsByEmail(employee.getEmail());
        if (!exists) {
            Employee employee1 = employeeRepository.save(employee);
            return employee1;
        }
        throw new IllegalArgumentException("Denna employee finns redan");
    }


    public void ping() {
        System.out.println("Ping");
    }
}
