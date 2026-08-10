package com.univest.task_tracker.service;



import java.util.List;

import org.springframework.stereotype.Service;

import com.univest.task_tracker.domain.Task;
import com.univest.task_tracker.exception.TaskNotFoundException;
import com.univest.task_tracker.repository.TaskRepository;

@Service
public class DatabaseService {

    private final TaskRepository taskRepository;

    public DatabaseService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Save Task
    public Task saveTask(Task task) {
        return taskRepository.save(task);
    }

    // Get All Tasks
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // Get Task By Id
    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found with id: " + id));
    }

    // Update Task
  // Update Task
public Task updateTask(Task task) {
    
    return taskRepository.save(task);
}

    // Delete Task
    public void deleteTask(Long id) {

        if (!taskRepository.existsById(id)) {
            throw new TaskNotFoundException("Task not found with id: " + id);
        }

        taskRepository.deleteById(id);
    }

    // Check if Task Exists
    public boolean existsById(Long id) {
        return taskRepository.existsById(id);
    }
    boolean existsByTitle(String title){
        return taskRepository.existsByTitle(title);
    }
  public boolean existsByTitleAndIdNot(String title, Long id) {
    return taskRepository.existsByTitleAndIdNot(title, id);
}

}