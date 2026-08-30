package com.codewithme.www.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.codewithme.www.entity.Task;
import com.codewithme.www.repository.TaskRepository;

public class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateTask() {

        Task task = new Task();
        task.setTitle("JUnit Testing");
        task.setDescription("Testing create method");
        task.setStatus("Pending");

        when(taskRepository.save(any(Task.class))).thenReturn(task);

        Task savedTask = taskService.createTask(task);

        assertNotNull(savedTask);
        assertEquals("JUnit Testing", savedTask.getTitle());

        verify(taskRepository, times(1)).save(task);
    }

    @Test
    void testGetTaskById() {

        Task task = new Task();
        task.setId(1L);
        task.setTitle("Spring Boot");

        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));

        Optional<Task> result = taskService.getTaskById(1L);

        assertTrue(result.isPresent());
        assertEquals("Spring Boot", result.get().getTitle());
    }

    @Test
    void testUpdateTask() {

        Task existing = new Task();
        existing.setId(1L);
        existing.setTitle("Old Title");

        Task updated = new Task();
        updated.setTitle("New Title");
        updated.setDescription("Updated");
        updated.setStatus("Completed");

        when(taskRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(taskRepository.save(any(Task.class))).thenReturn(existing);

        Task result = taskService.updateTask(1L, updated);

        assertEquals("New Title", result.getTitle());
        verify(taskRepository).save(existing);
    }

    @Test
    void testDeleteTask() {

        when(taskRepository.existsById(1L)).thenReturn(true);

        doNothing().when(taskRepository).deleteById(1L);

        taskService.deleteTask(1L);

        verify(taskRepository).deleteById(1L);
    }
}