package com.univest.task_tracker;//it tells java where is class belongs to this package;

// JUnit annotation to mark a method as a test
import org.junit.jupiter.api.Test;//it imports test annotation
import org.springframework.beans.factory.annotation.Autowired;//it imports autowired like it itself inject mcv object i it
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;//create a MOCKMVC  object
import org.springframework.boot.test.context.SpringBootTest;//it tells spring to start the entire application before running
import org.springframework.http.MediaType;//its like header we select in postman
import org.springframework.test.web.servlet.MockMvc;//its import testing tool
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest//start spring boot application 
@AutoConfigureMockMvc//creates MOCKMVC
public class TaskControllerTest {

    // Spring creates MockMvc object and injects it here
    @Autowired//THIS IS DEPENDENCY INJECTION
    private MockMvc mockMvc;//it tells 

  

    @Test//it tells that this is test and it can be run by gradle.test
    void createTask() throws Exception {

        // Same JSON we normally send from Postman
        String taskJson = """
        {
            "title":"Learn Spring Boot",
            "description":"Complete JUnit Testing"
        }
        """;

        // Simulate POST /tasks request
        mockMvc.perform(post("/tasks")

                // Tell Spring that body is JSON
                .contentType(MediaType.APPLICATION_JSON)

                // Send JSON body
                .content(taskJson))

                // Expect HTTP Status 200 OK
                .andExpect(status().isOk());

    }

    @Test
    void getTaskById() throws Exception {

        // First create one task
        String taskJson = """
        {
            "title":"Java Revision",
            "description":"Practice Spring Boot"
        }
        """;

        // Save task into database
        mockMvc.perform(post("/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(taskJson));

        // Now retrieve that task
        mockMvc.perform(get("/tasks/4"))

                // Expect HTTP 200
                .andExpect(status().isOk())

                // Check title
                .andExpect(jsonPath("$.title")
                        .value("Java Revision"))

                // Check description
                .andExpect(jsonPath("$.description")
                        .value("Practice Spring Boot"));

    }

}


// ///Interview Questions

// You should now be able to answer these confidently:

// What is JUnit?
// A Java testing framework used to write and run tests.
// What is @SpringBootTest?
// It starts the complete Spring Boot application context for testing.
// What is MockMvc?
// A Spring testing utility that simulates HTTP requests without using Postman.
// Why do we use .andExpect()?
// To verify that the API response matches the expected status or JSON values.
// Why do we use jsonPath()?
// To access and verify specific fields inside the JSON response.