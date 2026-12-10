package com.dharaneesh.taskapi;

import com.dharaneesh.taskapi.dto.TaskRequest;
import com.dharaneesh.taskapi.exception.TaskNotFoundException;
import com.dharaneesh.taskapi.model.Task;
import com.dharaneesh.taskapi.model.TaskPriority;
import com.dharaneesh.taskapi.model.TaskStatus;
import com.dharaneesh.taskapi.repository.TaskRepository;
import com.dharaneesh.taskapi.service.TaskService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Unit tests of the service logic with the repository mocked.
 */
@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    @Test
    void createAppliesDefaultsAndTrimsTitle() {
        when(taskRepository.save(any(Task.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Task created = taskService.create(new TaskRequest("  Plan sprint  ", null, null, null, null));

        assertEquals("Plan sprint", created.getTitle());
        assertEquals(TaskStatus.TODO, created.getStatus());
        assertEquals(TaskPriority.MEDIUM, created.getPriority());
    }

    @Test
    void updateKeepsStatusAndPriorityWhenOmitted() {
        Task existing = new Task();
        existing.setTitle("Old");
        existing.setStatus(TaskStatus.IN_PROGRESS);
        existing.setPriority(TaskPriority.HIGH);
        when(taskRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(taskRepository.save(any(Task.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Task updated = taskService.update(1L, new TaskRequest("New", "desc", null, null, null));

        assertEquals("New", updated.getTitle());
        assertEquals("desc", updated.getDescription());
        assertEquals(TaskStatus.IN_PROGRESS, updated.getStatus());
        assertEquals(TaskPriority.HIGH, updated.getPriority());
    }

    @Test
    void findByIdThrowsWhenTaskDoesNotExist() {
        when(taskRepository.findById(7L)).thenReturn(Optional.empty());

        TaskNotFoundException ex = assertThrows(TaskNotFoundException.class, () -> taskService.findById(7L));

        assertEquals("Task with id 7 was not found", ex.getMessage());
    }

    @Test
    void deleteThrowsAndDoesNotDeleteWhenTaskDoesNotExist() {
        when(taskRepository.findById(9L)).thenReturn(Optional.empty());

        assertThrows(TaskNotFoundException.class, () -> taskService.delete(9L));

        verify(taskRepository, never()).delete(any(Task.class));
    }
}
