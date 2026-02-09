package com.manideep.taskmanager.exceptions;

import com.manideep.taskmanager.dtos.ApiResponse;
import com.manideep.taskmanager.entity.TaskStatus;
import java.util.Arrays;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ApiResponse<Void>> handleBodyValidation(
    MethodArgumentNotValidException ex
  ) {
    List<ApiError> errors = ex
      .getBindingResult()
      .getFieldErrors()
      .stream()
      .map(this::toApiError)
      .toList();

    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
      ApiResponse.error(errors)
    );
  }

  private ApiError toApiError(FieldError err) {
    String message = (err.getDefaultMessage() != null)
      ? err.getDefaultMessage()
      : "Invalid value";
    return ApiError.validation(err.getField(), message);
  }

  @ExceptionHandler(TaskNotFoundException.class)
  public ResponseEntity<ApiResponse<Void>> handleTaskNotFound(
    TaskNotFoundException ex
  ) {
    ApiError error = new ApiError("TASK_NOT_FOUND", ex.getMessage(), "id");

    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
      ApiResponse.error(List.of(error))
    );
  }

  @ExceptionHandler(MethodArgumentTypeMismatchException.class)
  public ResponseEntity<ApiResponse<Void>> handleTypeMismatch(
    MethodArgumentTypeMismatchException ex
  ) {
    if (
      "status".equals(ex.getName()) && ex.getRequiredType() == TaskStatus.class
    ) {
      String allowed = Arrays.stream(TaskStatus.values())
        .map(Enum::name)
        .reduce((a, b) -> a + "," + b)
        .orElse("");

      ApiError error = ApiError.validation(
        "status",
        "Invalid status, Allowed values: " + allowed
      );

      return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
        ApiResponse.error(List.of(error))
      );
    }

    ApiError error = ApiError.validation(ex.getName(), "Invalid value");
    return ResponseEntity.badRequest().body(ApiResponse.error(List.of(error)));
  }
}
