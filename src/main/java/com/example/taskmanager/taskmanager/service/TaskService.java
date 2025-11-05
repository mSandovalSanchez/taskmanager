package com.example.taskmanager.taskmanager.service;

import com.example.taskmanager.taskmanager.dto.TaskDTO;
import com.example.taskmanager.taskmanager.model.*;
import java.util.List;

public interface TaskService {
    Task create(TaskDTO dto, String username);
    List<Task> listAll();
    List<Task> listByUser(String username);
    Task getById(Long id, String username);
    Task update(Long id, TaskDTO dto, String username);
    void delete(Long id, String username);
}
