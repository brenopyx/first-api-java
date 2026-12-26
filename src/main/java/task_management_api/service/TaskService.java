package task_management_api.service;

import org.springframework.stereotype.Service;
import task_management_api.dto.TaskRequestDTO;
import task_management_api.dto.TaskResponseDTO;
import task_management_api.dto.TaskUpdateRequestDTO;
import task_management_api.entity.Task;
import task_management_api.exception.ResourceNotFoundException;
import task_management_api.repository.TaskRepository;

import java.lang.module.ResolutionException;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public TaskResponseDTO createTask(TaskRequestDTO request) {
        Task task = new Task();

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());

        Task savedTask = taskRepository.save(task);

        TaskResponseDTO response = new TaskResponseDTO();

        response.setId(savedTask.getId());
        response.setTitle(savedTask.getTitle());
        response.setDescription(savedTask.getDescription());
        response.setCompleted(savedTask.isCompleted());
        response.setCreatedAt(savedTask.getCreatedAt());

        return response;
    }

    public List<TaskResponseDTO> getAllTasks() {

        return taskRepository.findAll()
                .stream()
                .map(task -> {
                    TaskResponseDTO response = new TaskResponseDTO();

                    response.setId(task.getId());
                    response.setTitle(task.getTitle());
                    response.setDescription(task.getDescription());
                    response.setCompleted(task.isCompleted());
                    response.setCreatedAt(task.getCreatedAt());

                    return response;
                })
                .collect(Collectors.toList());
    }

    public TaskResponseDTO getTaskById(Long id) {
        return taskRepository.findById(id)
                .map(task -> {
                    TaskResponseDTO response = new TaskResponseDTO();
                    response.setId(task.getId());
                    response.setTitle(task.getTitle());
                    response.setDescription(task.getDescription());
                    response.setCompleted(task.isCompleted());
                    response.setCreatedAt(task.getCreatedAt());

                    return response;
                })
                .orElseThrow(() -> new ResourceNotFoundException("Task with id " + id + " does not exist"));
    }

    public TaskResponseDTO updateTask(Long id, TaskUpdateRequestDTO request) {
        return taskRepository.findById(id)
                .map(task ->  {
                    task.setTitle(request.getTitle());
                    task.setDescription(request.getDescription());
                    task.setCompleted(request.isCompleted());

                    Task savedTask = taskRepository.save(task);

                    TaskResponseDTO response = new TaskResponseDTO();

                    response.setId(savedTask.getId());
                    response.setTitle(savedTask.getTitle());
                    response.setDescription(savedTask.getDescription());
                    response.setCompleted(savedTask.isCompleted());
                    response.setCreatedAt(savedTask.getCreatedAt());

                    return response;
                })
                .orElseThrow(() -> new ResourceNotFoundException("Task with id " + id + " does not exist"));
    }

    public void deleteTaskById(Long id) {
        taskRepository.findById(id)
                .map(task ->  {
                    taskRepository.delete(task);
                    return "Task has been deleted";
                })
                .orElseThrow(() ->  new ResourceNotFoundException("Task with id " + id + " does not exist"));
    }
}
