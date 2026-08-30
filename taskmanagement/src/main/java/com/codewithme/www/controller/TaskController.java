package com.codewithme.www.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.codewithme.www.dto.ApiResponse;
import com.codewithme.www.entity.Task;
import com.codewithme.www.service.TaskService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<ApiResponse<Task>> createTask(@Valid @RequestBody Task task) {

        Task createdTask = taskService.createTask(task);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Task created successfully", createdTask));
    }

    // READ ALL (Pagination + Sorting)
    @GetMapping
    public ResponseEntity<ApiResponse<Page<Task>>> getTasks(Pageable pageable) {

        Page<Task> tasks = taskService.getTasks(pageable);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Tasks fetched successfully", tasks));
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Task>> getTaskById(@PathVariable Long id) {

        Optional<Task> task = taskService.getTaskById(id);

        if (task.isPresent()) {
            return ResponseEntity.ok(
                    new ApiResponse<>(true, "Task found", task.get()));
        }

        return ResponseEntity.notFound().build();
    }

    // SEARCH
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<Task>>> searchTasks(@RequestParam String title) {

        List<Task> tasks = taskService.searchTasks(title);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Search completed successfully", tasks));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Task>> updateTask(
            @PathVariable Long id,
            @Valid @RequestBody Task task) {

        Task updatedTask = taskService.updateTask(id, task);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Task updated successfully", updatedTask));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteTask(@PathVariable Long id) {

        taskService.deleteTask(id);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Task deleted successfully", "Deleted"));
    }
}