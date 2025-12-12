package com.example.demo.Repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Entity.Task;

@Repository
public interface TaskRepository  extends JpaRepository<Task, Long>{
	
	Page<Task> findByUserId(Long userId, Pageable pageable);


}
