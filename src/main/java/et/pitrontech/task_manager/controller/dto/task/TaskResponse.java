package et.pitrontech.task_manager.controller.dto.task;

import et.pitrontech.task_manager.model.TaskStatus;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskResponse {

    private UUID id;
    private String title;
    private String description;
    private TaskStatus status;
    private UUID userId;
    private Instant createdAt;
    private Instant updatedAt;
}
