package com.example.demo.Controller;

import com.example.demo.Dto.TaskRequestDto;
import com.example.demo.Dto.TaskResponseDto;
import com.example.demo.Exception.EntityNotFoundException;
import com.example.demo.Service.TaskService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin("http://localhost:3000/")
public class TaskController {

    @Autowired
    private TaskService taskService;


    //  CREATE TASK
    @PostMapping
    public ResponseEntity<TaskResponseDto> createTask(@Valid @RequestBody TaskRequestDto taskRequest)
            throws EntityNotFoundException {

        TaskResponseDto response = taskService.createTask(taskRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    // GET TASK BY ID
    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDto> getTaskById(@PathVariable Long id)
            throws EntityNotFoundException {

        TaskResponseDto response = taskService.getTaskById(id);
        return ResponseEntity.ok(response);
    }


    // GET ALL TASKS WITH PAGINATION
    @GetMapping
    public ResponseEntity<Page<TaskResponseDto>> getAllTasks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Page<TaskResponseDto> tasks = taskService.getAllTasks(page,size);

        return ResponseEntity.ok(tasks);
    }


    // UPDATE TASK
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDto> updateTask(
            @PathVariable Long id,
            @Valid @RequestBody TaskRequestDto taskRequest
    ) throws EntityNotFoundException {

        TaskResponseDto response = taskService.updateTask(id, taskRequest);
        return ResponseEntity.ok(response);
    }


    // DELETE TASK
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTask(@PathVariable Long id)
            throws EntityNotFoundException {

        taskService.deleteTask(id);
        return ResponseEntity.ok("Task deleted successfully");
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<Page<TaskResponseDto>> getUserTasks(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) throws EntityNotFoundException {

        Page<TaskResponseDto> tasks = taskService.getTasksByUser(userId, page, size);

        return ResponseEntity.ok(tasks);
    }
}
