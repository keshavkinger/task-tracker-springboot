package com.univest.task_tracker.exception;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Handles    Task.  Not.   F ound
   @ExceptionHandler(TaskNotFoundException.class)
public ResponseEntity<String> handleTaskNotFoundException(TaskNotFoundException ex) {

    return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(ex.getMessage());
}
    //Handles Validation Errors
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleValidationException(MethodArgumentNotValidException ex) {

        String message = ex.getBindingResult()
                .getFieldError()
                .getDefaultMessage();

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(message);
    }
    @ExceptionHandler(HttpMessageNotReadableException.class)
public ResponseEntity<String> handleInvalidJson(
        HttpMessageNotReadableException ex) {

    return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body("Title and description must be String");
}
    @ExceptionHandler(InvalidTaskArgument.class)
public ResponseEntity<String> handleInvalidTaskArgument(
        InvalidTaskArgument ex) {

    return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(ex.getMessage());
}
}