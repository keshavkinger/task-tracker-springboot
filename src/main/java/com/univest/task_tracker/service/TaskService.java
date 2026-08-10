package com.univest.task_tracker.service;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.univest.task_tracker.domain.Status;
import com.univest.task_tracker.domain.Task;
import com.univest.task_tracker.dto.TaskRequestDTO;
import com.univest.task_tracker.dto.TaskResponseDTO;
import com.univest.task_tracker.exception.InvalidTaskArgument;
import com.univest.task_tracker.mapper.TaskMapper;
@Service//it tells spring that this class is a service class and it will be used to write business logic and it will be automatically detected by spring during component scanning; and it will be automatically registered as a bean in the spring application context and it can be injected into other components like controllers or other services using @Autowired annotation;
public class TaskService {//this class is used to write business logic and it will be automatically detected by spring during component scanning; and it will be automatically registered as a bean in the spring application context and it can be injected into other components like controllers or other services using @Autowired annotation;

    private final DatabaseService databaseService;
    private final TaskMapper taskMapper;//it means only this file should use repository and changes made once should be final

    public TaskService(DatabaseService databaseService,TaskMapper taskMapper) {//its a constructor which is used to initialize the taskRepository object and it will be automatically called by spring when this class is instantiated and it will inject the taskRepository bean into this class;
       this.databaseService= databaseService;
        this.taskMapper=taskMapper;//this is used to initialize the taskRepository object and it will be automatically called by spring when this class is instantiated and it will inject the taskRepository bean into this class;
    }

 public TaskResponseDTO createTask(TaskRequestDTO request) {
if (databaseService.existsByTitle(request.getTitle())) {
        throw new InvalidTaskArgument("Task title already exists");
    }
    Task task = taskMapper.toEntity(request);

    // Set default status
    task.setStatus(Status.TODO);

    // Set current date and time
    task.setCreatedAt(LocalDateTime.now());

    // Save task into database
    Task savedTask = databaseService.saveTask(task);

    return taskMapper.toResponse(savedTask);
}
   public List<TaskResponseDTO> getAllTasks() {

    List<Task> tasks = databaseService.getAllTasks();

    return tasks.stream()
            .map(taskMapper::toResponse)
            .toList();
}

//this method is used to get a task by its id from the database and it will be called by the controller when a GET request is made to the /tasks/{id} endpoint and it will return the task with the given id back to the controller and it will be returned back to the client as a response to the GET request made to the /tasks/{id} endpoint;
      public TaskResponseDTO getTaskById(Long id) {

    Task task = databaseService.getTaskById(id);

    return taskMapper.toResponse(task);
}
public TaskResponseDTO updateTask(Long id, TaskRequestDTO request) {

    Task existingTask = databaseService.getTaskById(id);

    if (databaseService.existsByTitleAndIdNot(
            request.getTitle(), id)) {

        throw new InvalidTaskArgument("Task title already exists");
    }

    existingTask.setTitle(request.getTitle());
    existingTask.setDescription(request.getDescription());

    Task updatedTask = databaseService.updateTask(existingTask);

    return taskMapper.toResponse(updatedTask);
}


       public void deleteTask(Long id) {

    databaseService.deleteTask(id);
}


    }
    
