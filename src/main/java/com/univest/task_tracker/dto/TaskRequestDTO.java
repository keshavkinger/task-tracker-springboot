package com.univest.task_tracker.dto;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import jakarta.validation.constraints.NotBlank;
public class TaskRequestDTO {
     @NotBlank(message = "Title cannot be empty")
      @JsonDeserialize(using = StrictStringDeserializer.class)
    private String title;
     @NotBlank(message = "Description cannot be empty")
     @JsonDeserialize(using = StrictStringDeserializer.class)
    private String description;
     public TaskRequestDTO(){
        
    }
 
    public String getTitle(){
        return title;
    }
    public String getDescription(){
        return description;
    }
    public void setTitle(String title){
        this.title=title;
    }
    public void setDescription(String description){
        this.description=description;
    }
}
