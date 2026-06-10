package et.pitrontech.task_manager.repository;

import et.pitrontech.task_manager.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TaskRepository extends JpaRepository<Task, UUID> {

    List<Task> findAllByUser_Id(UUID userId);

    Optional<Task> findByIdAndUser_Id(UUID id, UUID userId);
}
