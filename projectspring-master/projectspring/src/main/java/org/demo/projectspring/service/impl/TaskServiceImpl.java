package org.demo.projectspring.service.impl;

import org.demo.projectspring.dto.TaskRequest;
import org.demo.projectspring.exception.TaskNotFoundException;
import org.demo.projectspring.model.Task;
import org.demo.projectspring.model.TaskStatus;
import org.demo.projectspring.service.TaskService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class TaskServiceImpl implements TaskService {
    
    private final ConcurrentHashMap<UUID, Task> tasks = new ConcurrentHashMap<>();
    
    @Override
    public Task create(TaskRequest request) {
        validateDueDate(request.dueDate());
        
        UUID id = UUID.randomUUID();
        LocalDateTime createdAt = LocalDateTime.now();
        
        Task task = new Task(
            id,
            request.title(),
            request.description(),
            request.status(),
            createdAt,
            request.dueDate()
        );
        
        tasks.put(id, task);
        return task;
    }
    
    @Override
    public Task findById(UUID id) {
        Task task = tasks.get(id);
        if (task == null) {
            throw new TaskNotFoundException(id);
        }
        return task;
    }
    
    @Override
    public List<Task> findAll() {
        return new ArrayList<>(tasks.values());
    }
    
    @Override
    public Task update(UUID id, TaskRequest request) {
        validateDueDate(request.dueDate());
        
        Task existingTask = tasks.get(id);
        if (existingTask == null) {
            throw new TaskNotFoundException(id);
        }
        
        Task updatedTask = new Task(
            id,
            request.title(),
            request.description(),
            request.status(),
            existingTask.createdAt(),
            request.dueDate()
        );
        
        tasks.put(id, updatedTask);
        return updatedTask;
    }
    
    @Override
    public void delete(UUID id) {
        if (!tasks.containsKey(id)) {
            throw new TaskNotFoundException(id);
        }
        tasks.remove(id);
    }
    
    private void validateDueDate(LocalDateTime dueDate) {
        if (dueDate != null && dueDate.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Due date must be in the future");
        }
    }
}