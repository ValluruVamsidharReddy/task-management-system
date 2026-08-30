package com.codewithme.www.service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.codewithme.www.entity.Task;
import com.codewithme.www.repository.TaskRepository;

@Service
public class TaskService {

    private static final Logger logger =
            LoggerFactory.getLogger(TaskService.class);

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // CREATE
    public Task createTask(Task task) {

        logger.info("Creating task: {}", task.getTitle());

        Task savedTask = taskRepository.save(task);

        logger.info("Task created successfully with ID: {}", savedTask.getId());

        return savedTask;
    }

    // READ ALL (Pagination + Sorting)
    public Page<Task> getTasks(Pageable pageable) {

        logger.info("Fetching tasks - Page: {}, Size: {}",
                pageable.getPageNumber(),
                pageable.getPageSize());

        return taskRepository.findAll(pageable);
    }

    // READ BY ID
    public Optional<Task> getTaskById(Long id) {

        logger.info("Fetching task with ID: {}", id);

        return taskRepository.findById(id);
    }

    // SEARCH BY TITLE
    public List<Task> searchTasks(String title) {

        logger.info("Searching tasks with title: {}", title);

        return taskRepository.findByTitleContainingIgnoreCase(title);
    }

    // UPDATE
    public Task updateTask(Long id, Task task) {

        logger.info("Updating task with ID: {}", id);

        Task existingTask = taskRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Task not found with ID: {}", id);
                    return new RuntimeException("Task not found with ID: " + id);
                });

        existingTask.setTitle(task.getTitle());
        existingTask.setDescription(task.getDescription());
        existingTask.setStatus(task.getStatus());

        Task updatedTask = taskRepository.save(existingTask);

        logger.info("Task updated successfully with ID: {}", id);

        return updatedTask;
    }

    // DELETE
    public void deleteTask(Long id) {

        logger.info("Deleting task with ID: {}", id);

        if (!taskRepository.existsById(id)) {
            logger.error("Task not found with ID: {}", id);
            throw new RuntimeException("Task not found with ID: " + id);
        }

        taskRepository.deleteById(id);

        logger.info("Task deleted successfully with ID: {}", id);
    }
}