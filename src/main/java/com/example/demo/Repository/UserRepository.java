package com.example.demo.Repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Entity.Status;
import com.example.demo.Entity.User;
@Repository
public interface UserRepository extends JpaRepository<User,Long> {
	Page<User> findByStatus(Status status, Pageable pageable);
	
	Optional<User> findByEmail(String email);

}