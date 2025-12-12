package com.example.demo.Dto;

import java.time.LocalDateTime;

import com.example.demo.Entity.Task;
import com.fasterxml.jackson.annotation.JsonFormat;


public class TaskResponseDto {

    private Long id;

    private String title;

    private String description;

    // To show which user created the task
    private Long userId;
    private String userName;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy HH:mm")
    private LocalDateTime createdAt;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy HH:mm")
    private LocalDateTime updatedAt;
    
    public TaskResponseDto(Task task) {
    	this.id = task.getId();
    	this.title = task.getTitle();
    	this.description = task.getDescription();
    	this.userId = task.getUser().getId();
    	this.userName = task.getUser().getUserName();
    	this.createdAt =task.getCreatedAt();
    	this.updatedAt = task.getUpdatedAt();
    	
    }
    
    public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	
    
}
