package phelipe.dev.crudTarefas.service;

import org.apache.coyote.Response;
import org.springframework.stereotype.Service;
import phelipe.dev.crudTarefas.model.RequestTask;
import phelipe.dev.crudTarefas.model.ResponseTask;
import phelipe.dev.crudTarefas.model.entity.EntityTask;
import phelipe.dev.crudTarefas.repository.TaskRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ServiceTask {

    private final TaskRepository taskRepository;

    public ServiceTask(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public ResponseTask addTask(RequestTask request) {
        if(request.getTask().isBlank()) {
            return new ResponseTask(false,"Campo mensagem não pode ficar vazio");
        }
        EntityTask entityTask = new EntityTask(request.getTask(), LocalDateTime.now());

        taskRepository.save(entityTask);

        return new ResponseTask(true,"Tarefa adicionado com sucesso");
    }

    public ResponseTask removeTask(UUID id) {
        Optional<EntityTask> exist = taskRepository.findById(id);
        if(exist.isEmpty()) {
            return new ResponseTask(false, "Id da tarefa não encontrada");
        }

        taskRepository.deleteById(id);

        return new ResponseTask(true, "Tarefa removida com suceso");
    }

    public List<EntityTask> listAllTask() {
        return taskRepository.findAll();
    }

    public ResponseTask modifyTask(UUID id, String message) {
        Optional<EntityTask> exist = taskRepository.findById(id);
        if(exist.isEmpty()) {
            return new ResponseTask(false, "Tarefa não existente");
        }
        EntityTask task = exist.get();

        if(task.getTask().equals(message)) {
            return new ResponseTask(false, "As tarefas são idênticas");
        }

        task.setTask(message);

        taskRepository.save(task);

        return new ResponseTask(true, "Tarefa modificada com sucesso");
    }
}
