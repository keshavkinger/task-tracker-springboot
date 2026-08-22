package com.univest.task_tracker.mapper;

import org.springframework.stereotype.Component;

import com.univest.task_tracker.domain.Task;
import com.univest.task_tracker.dto.TaskRequestDTO;
import com.univest.task_tracker.dto.TaskResponseDTO;

@Component
public class TaskMapper {

    public Task toEntity(TaskRequestDTO request) {

        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());

        return task;
    }
    public TaskResponseDTO toResponse(Task task) {

        TaskResponseDTO response = new TaskResponseDTO();

        response.setId(task.getId());
        response.setTitle(task.getTitle());
        response.setDescription(task.getDescription());
        response.setStatus(task.getStatus());
        response.setCreatedAt(task.getCreatedAt());

        return response;
    }
}//this is used for table and what us the imop  and what is  dds this is the waynb djjhsb dhd sd dhsjs ///