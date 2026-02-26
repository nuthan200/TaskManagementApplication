package com.example.Task_3.service;

import com.example.Task_3.model.Task;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class TaskService {

    private Map<Integer, Task> taskMap = new HashMap<>();
    private AtomicInteger idCounter = new AtomicInteger(1);

    @PostConstruct
    public void init() {


        addTask(new Task(0, "Setup Project", "Create Spring Boot project",
                "TODO", "Nuthan", "HIGH", LocalDate.now().plusDays(3)));

        addTask(new Task(0, "Design API", "Create REST endpoints",
                "IN_PROGRESS", "Nuthan", "MEDIUM", LocalDate.now().plusDays(5)));

        addTask(new Task(0, "Angular UI", "Build Kanban board UI",
                "DONE", "Nuthan", "LOW", LocalDate.now().plusDays(7)));
    }

    public List<Task> getAllTasks() {
        return new ArrayList<>(taskMap.values());
    }

    public Task getTaskById(int id) {
        Task task = taskMap.get(id);
        if (task == null) {
            throw new RuntimeException("Task not found with id: " + id);
        }
        return task;
    }

    public List<Task> getByStatus(String status) {
        List<Task> result = new ArrayList<>();
        for (Task t : taskMap.values()) {
            if (t.getStatus().equalsIgnoreCase(status)) {
                result.add(t);
            }
        }
        return result;
    }

    public Task addTask(Task task) {
        int id = idCounter.getAndIncrement();
        task.setId(id);
        taskMap.put(id, task);
        return task;
    }

    public Task updateTask(int id, Task task) {
        if (!taskMap.containsKey(id)) {
            throw new RuntimeException("Task not found with id: " + id);
        }
        task.setId(id);
        taskMap.put(id, task);
        return task;
    }

    public void deleteTask(int id) {
        if (!taskMap.containsKey(id)) {
            throw new RuntimeException("Task not found with id: " + id);
        }
        taskMap.remove(id);
    }
}