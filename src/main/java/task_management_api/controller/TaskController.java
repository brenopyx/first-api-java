package task_management_api.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import task_management_api.dto.TaskRequestDTO;
import task_management_api.dto.TaskResponseDTO;
import task_management_api.dto.TaskUpdateRequestDTO;
import task_management_api.service.TaskService;

import java.net.http.HttpClient;
import java.util.List;

@RestController
@RequestMapping(value = "/api/tasks")
public class TaskController {
     private final TaskService taskService;

     public TaskController(TaskService taskService) {
         this.taskService = taskService;
     }

     @GetMapping
     public ResponseEntity<List<TaskResponseDTO>> findAll() {
         return ResponseEntity.ok(taskService.getAllTasks());
     }

     @GetMapping(value = "/{id}")
     public ResponseEntity<TaskResponseDTO> getTaskById(@PathVariable Long id) {
         return ResponseEntity.ok(taskService.getTaskById(id));
     }

     @PostMapping
     public ResponseEntity<TaskResponseDTO> createTask(
             @Valid @RequestBody TaskRequestDTO taskRequestDTO) {

         TaskResponseDTO response = taskService.createTask(taskRequestDTO);

         return ResponseEntity.status(HttpStatus.CREATED).body(response);
     }

     @PutMapping(value = "/{id}")
     public ResponseEntity<TaskResponseDTO> updateTask(
             @PathVariable Long id,
             @Valid @RequestBody TaskUpdateRequestDTO request) {

         return ResponseEntity.ok(taskService.updateTask(id, request));
     }

     @DeleteMapping(value = "/{id}")
     public ResponseEntity<Void> deleteTask(@PathVariable Long id) {

         taskService.deleteTaskById(id);

         return ResponseEntity.noContent().build();
     }
}
