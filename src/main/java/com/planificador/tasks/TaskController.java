package com.planificador.tasks;

import jakarta.validation.Valid;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
// CORS: permite que el navegador acepte peticiones desde tu página (otro origen).
// "*" sirve para practicar; en producción pon la URL real de tu frontend,
// por ejemplo origins = "http://127.0.0.1:5500"
@CrossOrigin(origins = "*")
public class TaskController {

    private final TaskRepository taskRepository;

    public TaskController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // GET /api/tasks -> todas las tareas (ordenadas por id)
    @GetMapping
    public List<Task> getAllTasks() {
        return taskRepository.findAll(Sort.by("id"));
    }

    // POST /api/tasks -> crea una tarea (responde 201 Created)
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Task createTask(@Valid @RequestBody Task task) {
        task.setId(null); // el id lo genera la base de datos, nunca el cliente
        return taskRepository.save(task);
    }

    // PUT /api/tasks/{id} -> actualiza una tarea existente
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @Valid @RequestBody Task data) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No existe una tarea con id " + id));

        task.setName(data.getName());
        task.setDescription(data.getDescription());
        task.setDueDate(data.getDueDate());
        task.setStatus(data.getStatus());

        return taskRepository.save(task);
    }

    // DELETE /api/tasks/{id} -> elimina una tarea (responde 204 No Content)
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTask(@PathVariable Long id) {
        if (!taskRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "No existe una tarea con id " + id);
        }
        taskRepository.deleteById(id);
    }
}
