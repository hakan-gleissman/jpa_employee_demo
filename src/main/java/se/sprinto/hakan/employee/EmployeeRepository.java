package se.sprinto.hakan.employee;

import org.springframework.data.jpa.repository.JpaRepository;
import se.sprinto.hakan.employee.model.Employee;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findByFullName(String fullName);

    boolean existsByEmail(String email);

}
