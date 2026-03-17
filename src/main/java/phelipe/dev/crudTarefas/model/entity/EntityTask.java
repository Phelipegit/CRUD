package phelipe.dev.crudTarefas.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "task")
@Getter
public class EntityTask {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Setter
    @NotBlank
    private String task;
    @NotNull
    private LocalDateTime time;

    public EntityTask(String message, LocalDateTime time) {
        this.task = message;
        this.time = time;
    }

    public EntityTask() {

    }
}
