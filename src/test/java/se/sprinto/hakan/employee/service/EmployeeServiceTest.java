package se.sprinto.hakan.employee.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import se.sprinto.hakan.employee.model.Employee;
import se.sprinto.hakan.employee.repository.EmployeeRepository;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@ActiveProfiles("test")
public class EmployeeServiceTest {
    @MockitoBean
    private CommandLineRunner commandLineRunner;

    @Autowired
    private EmployeeService employeeService;
    @Autowired
    private EmployeeRepository employeeRepository;

    @BeforeEach
    void setUp() {
        employeeRepository.deleteAll();
    }

    @Test
    void shouldAddEmployee() {
        Employee employee = new Employee();
        employee.setEmail("hakan@yahoo.com");
        employee.setFullName("Håkan Gleissman");
        employee.setStartDate(LocalDate.of(2005, 12, 3));

        Employee saved = employeeService.addEmployee(employee);

        assertNotNull(saved.getId());
    }
}
