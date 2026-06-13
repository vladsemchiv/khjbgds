package org.demo.projectspring.service;

import org.demo.projectspring.dto.TaskRequest;
import org.demo.projectspring.model.Task;
import java.util.List;
import java.util.UUID;

public interface TaskService {
    Task create(TaskRequest request);
    Task findById(UUID id);
    List<Task> findAll();
    Task update(UUID id, TaskRequest request);
    void delete(UUID id);
}