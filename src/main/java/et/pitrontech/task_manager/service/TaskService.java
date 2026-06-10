package et.pitrontech.task_manager.service;

import et.pitrontech.task_manager.controller.dto.task.CreateTaskRequest;
import et.pitrontech.task_manager.controller.dto.task.TaskResponse;
import et.pitrontech.task_manager.controller.dto.task.UpdateTaskRequest;
import et.pitrontech.task_manager.exception.TaskNotFoundException;
import et.pitrontech.task_manager.model.Task;
import et.pitrontech.task_manager.model.TaskStatus;
import et.pitrontech.task_manager.model.User;
import et.pitrontech.task_manager.repository.TaskRepository;
import et.pitrontech.task_manager.security.CurrentUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final CurrentUserService currentUserService;

    @Transactional
    public TaskResponse create(CreateTaskRequest request) {
        User user = currentUserService.getCurrentUser();

        Task task = Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .status(TaskStatus.PENDING)
                .user(user)
                .build();

        return toResponse(taskRepository.save(task));
    }

    @Transactional(readOnly = true)
    public List<TaskResponse> findAll() {
        User user = currentUserService.getCurrentUser();
        return taskRepository.findAllByUser_Id(user.getId()).stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public TaskResponse findById(UUID id) {
        User user = currentUserService.getCurrentUser();
        return taskRepository.findByIdAndUser_Id(id, user.getId())
                .map(this::toResponse)
                .orElseThrow(() -> new TaskNotFoundException(id));
    }

    @Transactional
    public TaskResponse update(UUID id, UpdateTaskRequest request) {
        User user = currentUserService.getCurrentUser();
        Task task = taskRepository.findByIdAndUser_Id(id, user.getId())
                .orElseThrow(() -> new TaskNotFoundException(id));

        if (request.getTitle() != null) {
            task.setTitle(request.getTitle());
        }
        if (request.getDescription() != null) {
            task.setDescription(request.getDescription());
        }
        if (request.getStatus() != null) {
            task.setStatus(request.getStatus());
        }

        return toResponse(taskRepository.save(task));
    }

    @Transactional
    public void delete(UUID id) {
        User user = currentUserService.getCurrentUser();
        Task task = taskRepository.findByIdAndUser_Id(id, user.getId())
                .orElseThrow(() -> new TaskNotFoundException(id));
        taskRepository.delete(task);
    }

    private TaskResponse toResponse(Task task) {
        return TaskResponse.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getStatus())
                .userId(task.getUser().getId())
                .createdAt(task.getCreatedAt())
                .updatedAt(task.getUpdatedAt())
                .build();
    }
}
