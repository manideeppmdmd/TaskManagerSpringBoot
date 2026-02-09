package com.manideep.taskmanager.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Task extends BaseEntity {

  @Size(min = 3, max = 80)
  private String title;

  @Size(min = 0, max = 500)
  private String description;

  @Enumerated(EnumType.STRING)
  private TaskStatus status;

  @NotNull
  @JsonFormat(pattern = "yyyy-MM-dd")
  @Future
  private LocalDate dueDate;
}
