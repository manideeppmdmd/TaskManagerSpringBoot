package com.manideep.taskmanager.mappers;

import com.manideep.taskmanager.dtos.CreateTaskRequestDTO;
import com.manideep.taskmanager.dtos.TaskResponseDTO;
import com.manideep.taskmanager.entity.Task;
import com.manideep.taskmanager.entity.TaskStatus;

public class TaskMapper {

  public static Task toEntity(CreateTaskRequestDTO dto) {
    return Task.builder()
      .title(dto.getTitle())
      .description(dto.getDescription())
      .status(TaskStatus.TODO)
      .dueDate(dto.getDueDate())
      .build();
  }

  public static TaskResponseDTO toDTO(Task task) {
    return TaskResponseDTO.builder()
      .id(task.getId())
      .title(task.getTitle())
      .description(task.getDescription())
      .status(task.getStatus())
      .dueDate(task.getDueDate())
      .createdAt(task.getCreatedAt())
      .updatedAt(task.getUpdatedAt())
      .build();
  }
}
