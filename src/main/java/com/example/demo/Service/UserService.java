package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.Dto.UserRequestDto;
import com.example.demo.Dto.UserResponseDto;
import com.example.demo.Entity.Role;
import com.example.demo.Entity.Status;
import com.example.demo.Entity.User;
import com.example.demo.Exception.EntityNotFoundException;
import com.example.demo.Exception.InValidStatusException;
import com.example.demo.Repository.RoleRepository;
import com.example.demo.Repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	
	private  UserRepository userRepository;
	@Autowired
    private  RoleRepository roleRepository;
	
	 public UserResponseDto createUser(UserRequestDto userRequest) throws EntityNotFoundException {
	        // Find Role
//	        Role role = roleRepository.findById(userRequest.getRoleId())
//	                .orElseThrow(() -> new EntityNotFoundException("Role not found with id: " + userRequest.getRoleId()));

	        // Create User entity without builder
	        User user = new User();
	        user.setUserName(userRequest.getName());
	        user.setEmail(userRequest.getEmail());
	        user.setPassword(userRequest.getPassword());
	        user.setNumber(userRequest.getMobile());
	        user.setRole(null);
	        user.setStatus(Status.PENDING);  // default status

	        User savedUser = userRepository.save(user);
	        return new UserResponseDto(savedUser);
	    }
	 
	 
	 public UserResponseDto getUserById(Long id) throws EntityNotFoundException {
	        User user = userRepository.findById(id)
	                .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + id));
	        return new UserResponseDto(user);
	    }
	 
	 
	 public Page<UserResponseDto> getAllUsers( Pageable pageable) {
	        Page<User> users = userRepository.findAll(pageable);
	        
	        return users.map(UserResponseDto::new);
	    }
	 
	 
	 public UserResponseDto updateUser(Long id, UserRequestDto userRequest) throws EntityNotFoundException {
	        User user = userRepository.findById(id)
	                .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + id));

	        Role role = roleRepository.findById(userRequest.getRoleId())
	                .orElseThrow(() -> new EntityNotFoundException("Role not found with id: " + userRequest.getRoleId()));

	        user.setUserName(userRequest.getName());
	        user.setEmail(userRequest.getEmail());
	        user.setPassword(userRequest.getPassword());
	        user.setNumber(userRequest.getMobile());
	        user.setRole(role);

	        User updatedUser = userRepository.save(user);
	        return new UserResponseDto(updatedUser);
	    }
	 
	
	 
	 public Page<UserResponseDto> getUsersByStatus(String status, int page, int size) throws InValidStatusException {
		 Status value;
		 try {
		        value = Status.valueOf(status.toUpperCase());
		    } catch (IllegalArgumentException e) {
		        throw new InValidStatusException("Invalid status: " + status +
		                ". Allowed values: ACTIVE, PENDING, INACTIVE");
		    }
		    Pageable pageable = PageRequest.of(page, size);

		    Page<User> users = userRepository.findByStatus(value, pageable);

		    return users.map(UserResponseDto::new);
		}
	 
	// Activate user
	 public UserResponseDto activateUser(Long userId) throws EntityNotFoundException {
	     User user = userRepository.findById(userId)
	             .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + userId));

	     user.setStatus(Status.ACTIVE);
	     return new UserResponseDto(userRepository.save(user));
	 }
	 
	// Deactivate user
	 public UserResponseDto deactivateUser(Long userId) throws EntityNotFoundException {
	     User user = userRepository.findById(userId)
	             .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + userId));

	     user.setStatus(Status.INACTIVE);
	     return new UserResponseDto(userRepository.save(user));
	 }
	 
	 public UserResponseDto assignRole(Long userId, Long roleId) throws EntityNotFoundException {

		    User user = userRepository.findById(userId)
		            .orElseThrow(() -> new EntityNotFoundException("User not found"));

		    Role role = roleRepository.findById(roleId)
		            .orElseThrow(() -> new EntityNotFoundException("Role not found"));

		    user.setRole(role);
		    return new UserResponseDto(userRepository.save(user));
		}


}
