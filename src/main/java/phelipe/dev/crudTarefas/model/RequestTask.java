package phelipe.dev.crudTarefas.model;

import lombok.Getter;

@Getter
public class RequestTask {
    private String task;

    public RequestTask(String task) {
        this.task = task;
    }
}
