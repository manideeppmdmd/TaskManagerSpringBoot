package com.manideep.taskmanager.exceptions;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class ApiError {

  private String code;
  private String message;
  private String field;

  public static ApiError validation(String field, String message) {
    return new ApiError("VALIDATION_ERROR", message, field);
  }
}
