package org.demo.projectspring.exception;

import java.util.UUID;

public class TaskException extends RuntimeException {
    private final UUID taskId;
    
    public TaskException(String message, UUID taskId) {
        super(message);
        this.taskId = taskId;
    }
    
    public UUID getTaskId() {
        return taskId;
    }
}