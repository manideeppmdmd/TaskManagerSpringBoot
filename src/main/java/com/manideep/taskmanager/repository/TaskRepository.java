package com.manideep.taskmanager.repository;

import com.manideep.taskmanager.entity.Task;
import com.manideep.taskmanager.entity.TaskStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
  Page<Task> findByStatus(TaskStatus status, Pageable pageable);
}
