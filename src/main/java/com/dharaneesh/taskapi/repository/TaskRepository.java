package com.dharaneesh.taskapi.repository;

import com.dharaneesh.taskapi.model.Task;
import com.dharaneesh.taskapi.model.TaskPriority;
import com.dharaneesh.taskapi.model.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByStatus(TaskStatus status);

    List<Task> findByPriority(TaskPriority priority);

    List<Task> findByStatusAndPriority(TaskStatus status, TaskPriority priority);
}
