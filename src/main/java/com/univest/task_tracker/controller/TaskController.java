package com.univest.task_tracker.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.univest.task_tracker.dto.TaskRequestDTO;
import com.univest.task_tracker.dto.TaskResponseDTO;
import com.univest.task_tracker.exception.InvalidTaskArgument;
import com.univest.task_tracker.service.TaskService;

import jakarta.validation.Valid;
@RestController//it tells spring that this class is a controller class and it will be used to handle incoming HTTP requests and it will be automatically detected by spring during component scanning; and it will be automatically registered as a bean in the spring application context and it can be injected into other components like services or other controllers using @Autowired annotation;
@RequestMapping("/tasks")//it tells spring that this class will handle all the requests that are made to the /tasks endpoint and it will be automatically detected by spring during component scanning; and it will be automatically registered as a bean in the spring application context and it can be injected into other components like services or other controllers using @Autowired annotation;
public class TaskController {//this class is used to handle incoming HTTP requests and it will be automatically detected by spring during component scanning; and it will be automatically registered as a bean in the spring application context and it can be injected into other components like services or other controllers using @Autowired annotation;

    private final TaskService taskService;
    //it means only this file should use service and changes made once should be final

    public TaskController(TaskService taskService) {//its a constructor which is used to initialize the taskService object and it will be automatically called by spring when this class is instantiated and it will inject the taskService bean into this class;
        this.taskService = taskService;
     //this is used to initialize the taskService object and it will be automatically called by spring when this class is instantiated and it will inject the taskService bean into this class;
    }

@GetMapping
public List<TaskResponseDTO> getAllTasks() {

    return taskService.getAllTasks();
            
}
  @GetMapping("/{id}")
public TaskResponseDTO getTaskById(@PathVariable Long id) {

  

    return taskService.getTaskById(id);
}

   

   @PostMapping
public TaskResponseDTO createTask(@Valid @RequestBody TaskRequestDTO request) {
if (request.getTitle().equalsIgnoreCase(request.getDescription())) {
        throw new InvalidTaskArgument(
                "Title and description must be different"
        );
    }
   

    return taskService.createTask(request);

    
}
   @PutMapping("/{id}")
public TaskResponseDTO updateTask(@PathVariable Long id,
                                  @Valid @RequestBody TaskRequestDTO request) {

                                

    

    return taskService.updateTask(id,request);
}
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id){
        taskService.deleteTask(id);
}
}