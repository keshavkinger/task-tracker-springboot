package com.univest.task_tracker.dto;
import java.time.LocalDateTime;

import com.univest.task_tracker.domain.Status;

public class TaskResponseDTO {
    private Long id;
private String title;
private String description;
private Status status;
private LocalDateTime createdAt;
public TaskResponseDTO(){

}
public Long getId(){
    return id;  
}
public String getTitle(){
    return title;
}
public String getDescription(){
    return description;}
    public Status getStatus(){
        return status;
    }
    public LocalDateTime getCreatedAt(){
        return createdAt;
    }
    public void setId(Long id){
        this.id=id;
    }
    public void setTitle(String title){
        this.title=title;
    }
    public void setDescription(String description){
        this.description=description;
    }
    public void setStatus(Status status){
        this.status=status;
    }
    public void setCreatedAt(LocalDateTime createdAt){
        this.createdAt=createdAt;
    }}