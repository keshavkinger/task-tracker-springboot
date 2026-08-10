package com.univest.task_tracker.exception;

public class InvalidTaskArgument  extends RuntimeException{
    public InvalidTaskArgument(String  message){
        super(message);
    }
}
