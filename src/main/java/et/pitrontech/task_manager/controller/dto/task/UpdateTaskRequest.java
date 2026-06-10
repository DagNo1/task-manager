package et.pitrontech.task_manager.controller.dto.task;

import et.pitrontech.task_manager.model.TaskStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateTaskRequest {

    private String title;
    private String description;
    private TaskStatus status;
}
