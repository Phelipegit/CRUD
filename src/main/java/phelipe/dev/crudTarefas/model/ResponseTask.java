package phelipe.dev.crudTarefas.model;

import lombok.Getter;

@Getter
public class ResponseTask {
    private boolean success;
    private String message;

    public ResponseTask(boolean success, String message) {
        this.success = success;
        this.message = message;
    }
}
