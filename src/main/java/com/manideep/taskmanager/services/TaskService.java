package com.manideep.taskmanager.services;

import com.manideep.taskmanager.dtos.CreateTaskRequestDTO;
import com.manideep.taskmanager.dtos.TaskResponseDTO;
import com.manideep.taskmanager.dtos.UpdateTaskRequestDTO;
import com.manideep.taskmanager.dtos.UpdateTaskStatusRequestDTO;
import com.manideep.taskmanager.entity.Task;
import com.manideep.taskmanager.entity.TaskStatus;
import com.manideep.taskmanager.exceptions.TaskNotFoundException;
import com.manideep.taskmanager.mappers.TaskMapper;
import com.manideep.taskmanager.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TaskService implements ITaskService {

  private final TaskRepository taskRepository;

  @Override
  public TaskResponseDTO create(CreateTaskRequestDTO dto) {
    Task task = taskRepository.save(TaskMapper.toEntity(dto));

    return TaskMapper.toDTO(task);
  }

  @Override
  public TaskResponseDTO findTaskWithId(Long id) {
    Task task = taskRepository
      .findById(id)
      .orElseThrow(() ->
        new TaskNotFoundException("Task not found with id: " + id)
      );

    return TaskMapper.toDTO(task);
  }

  @Override
  public Page<TaskResponseDTO> findTasks(TaskStatus status, Pageable pageable) {
    Page<Task> tasks =
      status == null
        ? taskRepository.findAll(pageable)
        : taskRepository.findByStatus(status, pageable);

    return tasks.map(TaskMapper::toDTO);
  }

  @Override
  public TaskResponseDTO updateTask(Long id, UpdateTaskRequestDTO dto) {
    Task task = taskRepository
      .findById(id)
      .orElseThrow(() ->
        new TaskNotFoundException("Task not found with id: " + id)
      );

    task.setTitle(dto.getTitle());
    task.setDescription(dto.getDescription());
    task.setStatus(dto.getStatus());
    task.setDueDate(dto.getDueDate());

    this.taskRepository.save(task);

    return TaskMapper.toDTO(task);
  }

  @Override
  public TaskResponseDTO updateTaskStatus(
    Long id,
    UpdateTaskStatusRequestDTO dto
  ) {
    Task task = taskRepository
      .findById(id)
      .orElseThrow(() ->
        new TaskNotFoundException("Task not found with id: " + id)
      );

    task.setStatus(dto.getStatus());
    this.taskRepository.save(task);
    return TaskMapper.toDTO(task);
  }

  @Override
  public void deleteTask(Long id) {
    Task task = taskRepository
      .findById(id)
      .orElseThrow(() ->
        new TaskNotFoundException("Task not found with id: " + id)
      );

    this.taskRepository.delete(task);
  }
}
