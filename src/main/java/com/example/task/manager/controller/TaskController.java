package com.example.task.manager.controller;

import com.example.task.manager.dto.task.CreateTaskRequest;
import com.example.task.manager.dto.task.UpdateTaskRequest;
import com.example.task.manager.entity.Task;
import com.example.task.manager.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskService taskService;
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }
    @PostMapping
    public ResponseEntity<Task> createTask(
            @Valid @RequestBody CreateTaskRequest request) {
        return ResponseEntity.ok(
                taskService.createTask(request)
        );
    }
    @GetMapping("/{id}")
    public ResponseEntity<Task> getTask(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                taskService.getTaskById(id)
        );
    }
    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(
            @PathVariable Long id,
            @Valid @RequestBody UpdateTaskRequest request) {
        return ResponseEntity.ok(
                taskService.updateTask(id, request)
        );
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTask(
            @PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.ok("Task deleted successfully");
    }
}