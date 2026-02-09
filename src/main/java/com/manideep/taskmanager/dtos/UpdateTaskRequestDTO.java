package com.manideep.taskmanager.dtos;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.manideep.taskmanager.entity.TaskStatus;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateTaskRequestDTO {

  @NotBlank
  @Size(min = 3, max = 80)
  private String title;

  @Size(min = 0, max = 500)
  private String description;

  @NotNull(message = "Status is required")
  private TaskStatus status;

  @NotNull
  @JsonFormat(pattern = "yyyy-MM-dd")
  @Future
  private LocalDate dueDate;
}
