package se.sprinto.hakan.employee.service;

import org.springframework.stereotype.Service;
import se.sprinto.hakan.employee.repository.TaskRepository;

@Service
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }
    
}
