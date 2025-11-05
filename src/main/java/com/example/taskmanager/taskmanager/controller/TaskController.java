package com.example.taskmanager.taskmanager.controller;


import com.example.taskmanager.taskmanager.dto.TaskDTO;
import com.example.taskmanager.taskmanager.model.Task;
import com.example.taskmanager.taskmanager.service.TaskService;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // Lista todas las tareas (admin ve todas, user solo las suyas)
    @GetMapping
    public ResponseEntity<List<Task>> listTasks(Authentication auth) {
        String username = auth.getName();
        boolean isAdmin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        List<Task> tasks = isAdmin ? taskService.listAll() : taskService.listByUser(username);
        return ResponseEntity.ok(tasks);
    }

    // Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<Task> getTask(@PathVariable Long id, Authentication auth) {
        String username = auth.getName();
        Task task = taskService.getById(id, username);
        return ResponseEntity.ok(task);
    }

    // Crear nueva tarea
    @PostMapping
    public ResponseEntity<Task> create(@RequestBody TaskDTO dto, Authentication auth) {
        Task task = taskService.create(dto, auth.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(task);
    }

    // Actualizar tarea
    @PutMapping("/{id}")
    public ResponseEntity<Task> update(@PathVariable Long id, @RequestBody TaskDTO dto, Authentication auth) {
        Task task = taskService.update(id, dto, auth.getName());
        return ResponseEntity.ok(task);
    }

    // Eliminar tarea
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id, Authentication auth) {
        taskService.delete(id, auth.getName());
        return ResponseEntity.noContent().build();
    }
}
