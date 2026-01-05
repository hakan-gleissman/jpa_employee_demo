package se.sprinto.hakan.employee.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import se.sprinto.hakan.employee.model.Employee;
import se.sprinto.hakan.employee.repository.EmployeeRepository;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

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

    public Employee findOneEmployee(Long id) {
        Optional<Employee> optional = employeeRepository.findById(id);
        if (optional.isPresent()) {
            return optional.get();
        }
        throw new NoSuchElementException("Employee with id " + id + " not found");
    }

    public Employee update(Long id, String newFullName) {
        Employee existing = employeeRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Employee with id " + id + " not found"));

        existing.setFullName(newFullName);
        //existing.setTasks(updatedEmployee.getTasks());

        return employeeRepository.save(existing);
    }

    public void delete(Long id) {
        Employee existing = employeeRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Employee with id " + id + " not found"));

        employeeRepository.delete(existing);
    }

    public void ping() {
        System.out.println("Ping");
    }

    @Transactional
    public Employee getAndUpdate(Long id) {
        //metoden körs i en transaktion
        //antingen lyckas allt eller så misslyckas allt i denna metod
        Optional<Employee> employee = employeeRepository.findById(id);
        if (employee.isPresent()) {
            Employee e = employee.get();
            e.getTasks().size();
            e.setFullName("New name");
            //denna employee är hittad
            return e;
        }
        return null;

    }

    @Transactional
    public void saveEmployeeInTransaction(Employee employee) {
        employeeRepository.save(employee);

        employee.setFullName("Upddaterad namn");

        //throw new RuntimeException("Nåt går fel");

    }
}
