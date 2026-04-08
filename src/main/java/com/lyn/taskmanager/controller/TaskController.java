package com.lyn.taskmanager.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lyn.taskmanager.entity.Task;
import com.lyn.taskmanager.service.TaskService;

@RestController
@RequestMapping("/tasks")
public class TaskController {

  @Autowired
  private TaskService taskService;

  @PostMapping
  public Task createTask(@RequestBody Task task) {
    return taskService.createTask(task);
  }

  @GetMapping
  public List<Task> getTasks() {
    return taskService.getAllTasks();
  }

  @PutMapping("/{id}/complete")
  public Task completeTask(@PathVariable Long id) {
    return taskService.completeTask(id);
  }
}