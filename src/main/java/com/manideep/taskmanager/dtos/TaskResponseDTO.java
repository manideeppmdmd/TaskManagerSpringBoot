package com.manideep.taskmanager.dtos;

import com.manideep.taskmanager.entity.TaskStatus;
import java.time.Instant;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskResponseDTO {

  private long id;

  private String title;

  private String description;

  private TaskStatus status;

  private LocalDate dueDate;

  private Instant createdAt;

  private Instant updatedAt;
}
