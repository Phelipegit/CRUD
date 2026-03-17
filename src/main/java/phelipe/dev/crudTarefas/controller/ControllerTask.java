package phelipe.dev.crudTarefas.controller;

import org.springframework.web.bind.annotation.*;
import phelipe.dev.crudTarefas.model.RequestTask;
import phelipe.dev.crudTarefas.model.ResponseTask;
import phelipe.dev.crudTarefas.model.entity.EntityTask;
import phelipe.dev.crudTarefas.service.ServiceTask;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class ControllerTask {

    private final ServiceTask serviceTask;

    public ControllerTask(ServiceTask serviceTask) {
        this.serviceTask = serviceTask;
    }

    @PostMapping("/addtask")
    public ResponseTask addTask(@RequestBody RequestTask requestTask) {
        return serviceTask.addTask(requestTask);
    }

    @DeleteMapping("/removetask/{id}")
    public ResponseTask removeTask(@PathVariable UUID id) {
        return serviceTask.removeTask(id);
    }

    @GetMapping("/listall")
    public List<EntityTask> listAllTask() {
        return serviceTask.listAllTask();
    }

    @PutMapping("/update/{id}")
    public ResponseTask modifyTask(@RequestBody RequestTask request, @PathVariable UUID id) {
        return serviceTask.modifyTask(id,request.getTask());
    }
}
