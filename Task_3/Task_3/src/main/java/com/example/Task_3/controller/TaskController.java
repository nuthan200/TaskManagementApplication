package com.example.Task_3.controller;

import com.example.Task_3.model.Task;
import com.example.Task_3.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins =" * ")
@RestController
@RequestMapping("/tasks")

//@CrossOrigin(origins = "http://localhost:4200")  // for Angular
public class TaskController {

    @Autowired
    private TaskService service;

    @GetMapping
    public List<Task> getAll(@RequestParam(required = false) String status) {
        if (status != null) {
            return service.getByStatus(status);
        }
        return service.getAllTasks();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getById(@PathVariable int id) {
        Task task = service.getTaskById(id);
        return ResponseEntity.ok(task);
    }

    @PostMapping
    public ResponseEntity<Task> create(@RequestBody Task task) {
        Task created = service.addTask(task);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public Task update(@PathVariable int id, @RequestBody Task task) {
        return service.updateTask(id, task);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        service.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}