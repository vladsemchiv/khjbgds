package org.demo.projectspring.service.impl;

import org.demo.projectspring.dto.TaskRequest;
import org.demo.projectspring.exception.TaskNotFoundException;
import org.demo.projectspring.model.Task;
import org.demo.projectspring.model.TaskStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceImplTest {

    private TaskServiceImpl taskService;

    @BeforeEach
    void setUp() {
        taskService = new TaskServiceImpl();
    }

    @Test
    void shouldCreateTaskSuccessfully() {
        TaskRequest request = new TaskRequest(
                "Test Task",
                "Test Description",
                TaskStatus.TODO,
                LocalDateTime.now().plusDays(1)
        );

        Task createdTask = taskService.create(request);

        assertNotNull(createdTask.id());
        assertEquals("Test Task", createdTask.title());
        assertEquals(TaskStatus.TODO, createdTask.status());
        assertNotNull(createdTask.createdAt());
    }

    @Test
    void shouldThrowExceptionWhenDueDateIsInPast() {
        TaskRequest request = new TaskRequest(
                "Test Task",
                "Test Description",
                TaskStatus.TODO,
                LocalDateTime.now().minusDays(1)
        );

        assertThrows(IllegalArgumentException.class, () -> taskService.create(request));
    }

    @Test
    void shouldFindTaskById() {
        TaskRequest request = new TaskRequest(
                "Test Task",
                "Test Description",
                TaskStatus.TODO,
                LocalDateTime.now().plusDays(1)
        );

        Task createdTask = taskService.create(request);
        Task foundTask = taskService.findById(createdTask.id());

        assertEquals(createdTask.id(), foundTask.id());
        assertEquals(createdTask.title(), foundTask.title());
    }

    @Test
    void shouldThrowExceptionWhenTaskNotFound() {
        UUID randomId = UUID.randomUUID();
        assertThrows(TaskNotFoundException.class, () -> taskService.findById(randomId));
    }

    @Test
    void shouldReturnAllTasks() {
        TaskRequest request1 = new TaskRequest("Task 1", "Desc 1", TaskStatus.TODO, null);
        TaskRequest request2 = new TaskRequest("Task 2", "Desc 2", TaskStatus.IN_PROGRESS, null);

        taskService.create(request1);
        taskService.create(request2);

        List<Task> tasks = taskService.findAll();

        assertEquals(2, tasks.size());
    }

    @Test
    void shouldUpdateTaskSuccessfully() {
        TaskRequest createRequest = new TaskRequest(
                "Original Title",
                "Original Description",
                TaskStatus.TODO,
                LocalDateTime.now().plusDays(1)
        );

        Task createdTask = taskService.create(createRequest);

        TaskRequest updateRequest = new TaskRequest(
                "Updated Title",
                "Updated Description",
                TaskStatus.IN_PROGRESS,
                LocalDateTime.now().plusDays(2)
        );

        Task updatedTask = taskService.update(createdTask.id(), updateRequest);

        assertEquals(createdTask.id(), updatedTask.id());
        assertEquals("Updated Title", updatedTask.title());
        assertEquals(TaskStatus.IN_PROGRESS, updatedTask.status());
        assertEquals(createdTask.createdAt(), updatedTask.createdAt());
    }

    @Test
    void shouldDeleteTaskSuccessfully() {
        TaskRequest request = new TaskRequest(
                "Task to delete",
                "Description",
                TaskStatus.TODO,
                null
        );

        Task createdTask = taskService.create(request);
        taskService.delete(createdTask.id());

        assertThrows(TaskNotFoundException.class, () -> taskService.findById(createdTask.id()));
    }

    @Test
    void shouldThrowExceptionWhenDeletingNonExistentTask() {
        UUID randomId = UUID.randomUUID();
        assertThrows(TaskNotFoundException.class, () -> taskService.delete(randomId));
    }
}