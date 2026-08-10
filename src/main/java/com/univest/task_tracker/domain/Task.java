package com.univest.task_tracker.domain;//this is hert of our application it contains all the entities which are used in our application and these entities are used to create tables in database and also used to transfer data between different layers of application;
import java.time.LocalDateTime;///tells java to use LocalDateTime class which is used to store date and time in our application;

import jakarta.persistence.Column;//it tells java to use Column annotation which is used to specify column properties in database table;
import jakarta.persistence.Entity;//it tells java to use Entity annotation which is used to specify that this class is an entity and it will be mapped to a table in database;
import jakarta.persistence.GeneratedValue;//it tells java to use GeneratedValue annotation which is used to specify that the value of this field will be generated automatically by database;
import jakarta.persistence.GenerationType;//it tells java to use GenerationType class which is used to specify the strategy for generating the value of this field;
import jakarta.persistence.Id;//it tells java to use Id annotation which is used to specify that this field is the primary key of the table;
import jakarta.persistence.Table;//it tells java to use Table annotation which is used to specify the name of the table in database;
import jakarta.validation.constraints.NotBlank;//it tells java to use NotBlank annotation which is used to specify that this field cannot be null or empty;
import jakarta.validation.constraints.Size;//it tells java to use Size annotation which is used to specify the size of this field;
@Entity//it tells java to use Entity annotation which is used to specify that this class is an entity and it will be mapped to a table in database;
@Table(name = "KeshavsSpringbootTask")//it tells java to use Table annotation which is used to specify the name of the table in database;
public class Task {//this is entity class which is used to create table in database and also used to transfer data between different layers of application;
    @Id//it tells java to use Id annotation which is used to specify that this field is the primary key of the table;
    @GeneratedValue(strategy = GenerationType.IDENTITY)//it tells java to use GeneratedValue annotation which is used to specify that the value of this field will be generated automatically by database;
    private Long id;//this is primary key of the table and it will be generated automatically by database;
    @Column(nullable = false, length = 100)//it tells java to use Column annotation which is used to specify column properties in database table;
    @NotBlank(message = "Title cannot be empty")
@Size(min = 3, max = 100, message = "Title must be between 3 and 100 characters")
    private String title;
    @Size(max = 500, message = "Description cannot exceed 500 characters")

    private String description;
   private Status status;
   @Column(name = "created_at", nullable = false)//it tells java to use Column annotation which is used to specify column properties in database table;
    private LocalDateTime createdAt;
 public Task(){ //this is used to initialize objects
 }


  public Long getId(){
    return id;
 }
 public String getTitle(){
    return title;
 }
 public String getDescription(){
    return description;
 }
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
}

}