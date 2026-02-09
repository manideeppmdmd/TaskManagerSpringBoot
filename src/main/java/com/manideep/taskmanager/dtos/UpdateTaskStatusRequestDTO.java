package com.manideep.taskmanager.dtos;

import com.manideep.taskmanager.entity.TaskStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateTaskStatusRequestDTO {

  @NotNull(message = "Status is required")
  private TaskStatus status;
}
