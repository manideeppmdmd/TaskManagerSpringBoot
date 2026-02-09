package com.manideep.taskmanager.services;

import com.manideep.taskmanager.dtos.CreateTaskRequestDTO;
import com.manideep.taskmanager.dtos.TaskResponseDTO;
import com.manideep.taskmanager.dtos.UpdateTaskRequestDTO;
import com.manideep.taskmanager.dtos.UpdateTaskStatusRequestDTO;
import com.manideep.taskmanager.entity.TaskStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ITaskService {
  TaskResponseDTO create(CreateTaskRequestDTO dto);

  TaskResponseDTO findTaskWithId(Long id);

  Page<TaskResponseDTO> findTasks(TaskStatus status, Pageable pageable);

  TaskResponseDTO updateTask(Long id, UpdateTaskRequestDTO dto);

  TaskResponseDTO updateTaskStatus(Long id, UpdateTaskStatusRequestDTO dto);

  void deleteTask(Long id);
}
