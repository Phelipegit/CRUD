package phelipe.dev.crudTarefas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import phelipe.dev.crudTarefas.model.entity.EntityTask;

import java.util.UUID;

public interface TaskRepository extends JpaRepository<EntityTask, UUID> {
}
