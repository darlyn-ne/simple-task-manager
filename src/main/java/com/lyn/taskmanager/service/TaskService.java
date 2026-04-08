package com.lyn.taskmanager.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lyn.taskmanager.entity.Task;
import com.lyn.taskmanager.repository.TaskRepository;

@Service
public class TaskService {

  @Autowired
  private TaskRepository taskRepository;

  public Task createTask(Task task) {
    return taskRepository.save(task);
  }

  public List<Task> getAllTasks() {
    return taskRepository.findAll();
  }

  public Task completeTask(Long id) {
    Task task = taskRepository.findById(id).orElseThrow();
    task.setCompleted(true);
    return taskRepository.save(task);
  }
}