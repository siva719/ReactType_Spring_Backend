package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.Dto.TaskRequestDto;
import com.example.demo.Dto.TaskResponseDto;
import com.example.demo.Entity.Task;
import com.example.demo.Entity.User;
import com.example.demo.Exception.EntityNotFoundException;
import com.example.demo.Repository.TaskRepository;
import com.example.demo.Repository.UserRepository;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private UserRepository userRepository;


    
     // Helper Methods + All Operations (Create, Get, Update, Delete, Filter)
    
    private User findUser(Long userId) throws EntityNotFoundException {
        return userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + userId));
    }

    private Task findTask(Long id) throws EntityNotFoundException {
        return taskRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Task not found with id: " + id));
    }


    // CREATE TASK
    public TaskResponseDto createTask(TaskRequestDto dto) throws EntityNotFoundException {
        User user = findUser(dto.getUserId());
        Task task = new Task(dto.getTitle(), dto.getDescription(), user);
        return new TaskResponseDto(taskRepository.save(task));
    }


    // GET TASK BY ID
    public TaskResponseDto getTaskById(Long id) throws EntityNotFoundException {
        return new TaskResponseDto(findTask(id));
    }


    // GET ALL TASKS (Paginated)
    public Page<TaskResponseDto> getAllTasks(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return taskRepository.findAll(pageable).map(TaskResponseDto::new);
    }


    // UPDATE TASK
    public TaskResponseDto updateTask(Long id, TaskRequestDto dto) throws EntityNotFoundException {
        Task task = findTask(id);
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        return new TaskResponseDto(taskRepository.save(task));
    }


    // DELETE TASK
    public void deleteTask(Long id) throws EntityNotFoundException {
        taskRepository.delete(findTask(id));
    }


    // GET TASKS BY USER
    public Page<TaskResponseDto> getTasksByUser(Long userId, int page, int size)
            throws EntityNotFoundException {

        findUser(userId); 
        Pageable pageable = PageRequest.of(page, size);
        return taskRepository.findByUserId(userId, pageable)
                             .map(TaskResponseDto::new);
    }

}
