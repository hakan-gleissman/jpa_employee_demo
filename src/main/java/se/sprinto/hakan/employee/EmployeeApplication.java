package se.sprinto.hakan.employee;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.sprinto.hakan.employee.model.Employee;
import se.sprinto.hakan.employee.service.EmployeeService;

import java.time.LocalDate;

@SpringBootApplication
public class EmployeeApplication implements CommandLineRunner {
    private final EmployeeService employeeService;
    //private final EmployeeRepository employeeRepository;

    public EmployeeApplication(EmployeeService employeeService) {
        this.employeeService = employeeService;
        //this.employeeRepository = employeeRepository;
    }


    public static void main(String[] args) {
        SpringApplication.run(EmployeeApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        //startpunkten på vår applikation
        employeeService.ping();
        Employee toSave = new Employee();
        toSave.setEmail("hakan@gmail.com");
        toSave.setFullName("Håkan Gleissman");
        toSave.setStartDate(LocalDate.of(2025, 11, 7));
        Employee employee = employeeService.addEmployee(toSave);
        System.out.println(employee);

//        List<Employee> employeeList = employeeRepository.findAll();
//        employeeList.forEach(System.out::println);
//
//        Optional<Employee> optional = employeeRepository.findById(1L);
//        if (optional.isPresent()) {
//            Employee employee = optional.get();
//            System.out.println(employee);
//        }
//        Employee employee2 = employeeRepository.findById(1L)
//                .orElseThrow(() -> new NoSuchElementException("Ingen employee hittad"));
//        System.out.println(employee2);

    }
}
