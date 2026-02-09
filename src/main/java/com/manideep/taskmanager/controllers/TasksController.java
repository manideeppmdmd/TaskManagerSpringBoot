package com.manideep.taskmanager.controllers;

import com.manideep.taskmanager.dtos.ApiResponse;
import com.manideep.taskmanager.dtos.CreateTaskRequestDTO;
import com.manideep.taskmanager.dtos.Meta;
import com.manideep.taskmanager.dtos.TaskResponseDTO;
import com.manideep.taskmanager.dtos.UpdateTaskRequestDTO;
import com.manideep.taskmanager.dtos.UpdateTaskStatusRequestDTO;
import com.manideep.taskmanager.entity.TaskStatus;
import com.manideep.taskmanager.services.ITaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TasksController {

  private final ITaskService taskService;

  @PostMapping
  public ResponseEntity<ApiResponse<?>> postTask(
    @Valid @RequestBody CreateTaskRequestDTO createTaskDTO
  ) {
    TaskResponseDTO saved = this.taskService.create(createTaskDTO);

    return ResponseEntity.status(HttpStatus.CREATED).body(
      ApiResponse.success(saved)
    );
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<?>> getTaskWithId(@PathVariable Long id) {
    TaskResponseDTO task = this.taskService.findTaskWithId(id);

    return ResponseEntity.ok(ApiResponse.success(task));
  }

  @GetMapping
  public ResponseEntity<ApiResponse<?>> getTasks(
    @Valid @RequestParam(required = false) TaskStatus status,
    @PageableDefault(
      page = 0,
      size = 10,
      sort = "createdAt",
      direction = Sort.Direction.DESC
    ) Pageable pageable
  ) {
    Page<TaskResponseDTO> taskPage = taskService.findTasks(status, pageable);

    Meta meta = Meta.builder()
      .page(taskPage.getNumber())
      .size(taskPage.getSize())
      .total(taskPage.getTotalElements())
      .build();

    return ResponseEntity.ok(ApiResponse.success(taskPage.getContent(), meta));
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<?>> putTaskWithID(
    @PathVariable Long id,
    @Valid @RequestBody UpdateTaskRequestDTO dto
  ) {
    TaskResponseDTO task = this.taskService.updateTask(id, dto);

    return ResponseEntity.ok(ApiResponse.success(task));
  }

  @PatchMapping("/{id}/status")
  public ResponseEntity<ApiResponse<?>> patchTaskStatus(
    @PathVariable Long id,
    @Valid @RequestBody UpdateTaskStatusRequestDTO dto
  ) {
    return ResponseEntity.ok(
      ApiResponse.success(this.taskService.updateTaskStatus(id, dto))
    );
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<?>> deleteTaskWithId(
    @PathVariable Long id
  ) {
    this.taskService.deleteTask(id);
    return ResponseEntity.noContent().build();
  }
}
