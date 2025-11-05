package com.example.taskmanager.taskmanager.service;

import com.example.taskmanager.taskmanager.dto.TaskDTO;
import com.example.taskmanager.taskmanager.model.*;
import com.example.taskmanager.taskmanager.repository.TaskRepository;
import com.example.taskmanager.taskmanager.repository.UserRepository;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskServiceImpl(TaskRepository taskRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    @Override
    public Task create(TaskDTO dto, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado"));
        Task task = new Task();
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setDone(dto.isDone());
        task.setOwner(user);
        return taskRepository.save(task);
    }

    @Override
    public List<Task> listAll() {
        return taskRepository.findAll();
    }

    @Override
    public List<Task> listByUser(String username) {
        return taskRepository.findByOwnerUsername(username);
    }

    @Override
    public Task getById(Long id, String username) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tarea no encontrada"));
        checkPermission(task, username);
        return task;
    }

    @Override
    public Task update(Long id, TaskDTO dto, String username) {
        Task task = getById(id, username);
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setDone(dto.isDone());
        return taskRepository.save(task);
    }

    @Override
    public void delete(Long id, String username) {
        Task task = getById(id, username);
        taskRepository.delete(task);
    }

    private void checkPermission(Task task, String username) {
        User user = task.getOwner();
        if (!user.getUsername().equals(username) && !user.hasRole("ROLE_ADMIN")) {
            throw new AccessDeniedException("No tienes permisos para acceder a esta tarea");
        }
    }
}
