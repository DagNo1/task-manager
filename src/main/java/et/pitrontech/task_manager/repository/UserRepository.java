package et.pitrontech.task_manager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import et.pitrontech.task_manager.model.User;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}
