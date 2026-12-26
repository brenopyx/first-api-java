package task_management_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import task_management_api.entity.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
