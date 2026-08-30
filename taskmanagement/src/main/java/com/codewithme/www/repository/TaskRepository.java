package com.codewithme.www.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.codewithme.www.entity.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {

    // Search by title
    List<Task> findByTitleContainingIgnoreCase(String title);

    // Pagination & Sorting
    Page<Task> findAll(Pageable pageable);
}