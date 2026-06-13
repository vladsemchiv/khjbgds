package org.demo.projectspring.exception;

import java.util.UUID;

public class TaskNotFoundException extends TaskException {
    public TaskNotFoundException(UUID taskId) {
        super("Task not found with id: " + taskId, taskId);
    }
}