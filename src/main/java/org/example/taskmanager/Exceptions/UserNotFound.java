package org.example.taskmanager.Exceptions;

public class UserNotFound extends RuntimeException{
    private String message;

    public UserNotFound(String msg){
        super(msg);
        this.message=msg;
    }

}
