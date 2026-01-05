package se.sprinto.hakan.employee.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.sprinto.hakan.employee.model.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {

}
