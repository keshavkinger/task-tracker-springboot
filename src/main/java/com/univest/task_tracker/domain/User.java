package com.univest.task_tracker.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity//this tells JPA/Hibernate that an entity should be mapped to database
@Table(name = "users")//name of table is users
public class User {

    @Id//tells that primary key opf table is id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//it tells that database should automatically increment id for new users
    private Long id;

    private String username;//a new column and its type is string

    private String password;

    @Enumerated(EnumType.STRING)//store the enum as name/string in database
    private Role role;

    public User() {//to create an entity/intitialize
    }

    public Long getId() {//set sets the values and get return the value;
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}