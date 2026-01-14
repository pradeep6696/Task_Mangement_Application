package org.example.taskmanager.Exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value= HttpStatus.NOT_FOUND)
public class TaskNotFound  extends RuntimeException{
    private String message;
    public TaskNotFound(String msg){
        super(msg);
        this.message=msg;
    }
}
