package com.manideep.taskmanager.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Builder
@AllArgsConstructor
@Getter
public class Meta {

  private Integer page;
  private Integer size;
  private Long total;
}
