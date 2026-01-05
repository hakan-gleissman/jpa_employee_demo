package se.sprinto.hakan.employee;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.sprinto.hakan.employee.model.Employee;
import se.sprinto.hakan.employee.model.Task;
import se.sprinto.hakan.employee.service.EmployeeService;
import se.sprinto.hakan.employee.service.TaskService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class EmployeeApplication implements CommandLineRunner {
    private final EmployeeService employeeService;
    private TaskService taskService;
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

//        Employee employee = employeeService.getAndUpdate(3L);
//
//        System.out.println(employee);
//        List<Task> tasks = employee.getTasks();
//        for (Task task : tasks) {
//            System.out.println(task);
//        }
        Employee employee = new Employee();
        employee.setFullName("Zlatan Persson");
        employee.setStartDate(LocalDate.of(2025, 12, 14));
        employee.setEmail("pelle17@yahoo.com");

        Task task1 = new Task();
        task1.setEmployee(employee);
        task1.setDescription("Beskrivning..");

        List<Task> tasks = new ArrayList<>();
        tasks.add(task1);

        employee.setTasks(tasks);

        employeeService.saveEmployeeInTransaction(employee);
    }
}
