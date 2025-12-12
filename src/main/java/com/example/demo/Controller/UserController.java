package com.example.demo.Controller;

import com.example.demo.Dto.UserRequestDto;
import com.example.demo.Dto.UserResponseDto;
import com.example.demo.Exception.EntityNotFoundException;
import com.example.demo.Exception.InValidStatusException;
import com.example.demo.Service.UserService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin("http://localhost:3000/")
public class UserController {

    @Autowired
    private UserService userService;

    //  GET USER BY ID
    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> getUserById(@PathVariable Long id) 
            throws EntityNotFoundException {

        UserResponseDto response = userService.getUserById(id);
        return ResponseEntity.ok(response);
    }


    // GET ALL USERS WITH PAGINATION
    @GetMapping
    public ResponseEntity<Page<UserResponseDto>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<UserResponseDto> users = userService.getAllUsers(pageable);

        return ResponseEntity.ok(users);
    }


    //  UPDATE USER
    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDto> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UserRequestDto userRequest
    ) throws EntityNotFoundException {

        UserResponseDto response = userService.updateUser(id, userRequest);
        return ResponseEntity.ok(response);
    }


    @GetMapping("/by-status")
    public ResponseEntity<Page<UserResponseDto>> getUsersByStatus(
            @RequestParam(defaultValue = "ACTIVE") String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) throws InValidStatusException {

      

        Page<UserResponseDto> users = userService.getUsersByStatus(status, page, size);

        return ResponseEntity.ok(users);
    }

  
    
    // Activate User
    @PutMapping("/{id}/activate")
    public ResponseEntity<UserResponseDto> activateUser(@PathVariable Long id) throws EntityNotFoundException {
        return ResponseEntity.ok(userService.activateUser(id));
    }

    // Deactivate User
    @PutMapping("/{id}/deactivate")
    public ResponseEntity<UserResponseDto> deactivateUser(@PathVariable Long id) throws EntityNotFoundException {
        return ResponseEntity.ok(userService.deactivateUser(id));
    }
    
    @PutMapping("/{userId}/assign-role/{roleId}")
    public ResponseEntity<UserResponseDto> assignRole(
            @PathVariable Long userId,
            @PathVariable Long roleId
    ) throws EntityNotFoundException {
        return ResponseEntity.ok(userService.assignRole(userId, roleId));
    }

}
