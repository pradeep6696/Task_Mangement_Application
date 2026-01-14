package org.example.taskmanager.Exceptions;

public class ApiException extends RuntimeException{
    private String message;
    public ApiException(String msg){
        super(msg);
        this.message=msg;
    }
}
