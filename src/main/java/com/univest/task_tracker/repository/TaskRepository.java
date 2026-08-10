package com.univest.task_tracker.repository;//this places file in repo package which is used to store all the repository classes which are used to interact with database and perform crud operations on database;

import org.springframework.data.jpa.repository.JpaRepository;//it briongs jparepo without it we need to write sql query by ourself

import com.univest.task_tracker.domain.Task;//it tells repo that i will handle task entity

public interface TaskRepository extends JpaRepository<Task, Long> {//it tells repo that i will handle task entity and the primary key of task entity is of type long
//task is entity object and Long is type of primarykey
//implemntation of this interface is provided by spring boot automatically we dont need to write any implementation for this interface
boolean existsByTitle(String title);
boolean existsByTitleAndIdNot(String title, Long id);
}
//////o. TaskRepository extends JpaRepository, and Spring Data JPA automatically provides the implementation of methods like save(), findAll(), findById(), and deleteById() at runtime. I only declare the interface.