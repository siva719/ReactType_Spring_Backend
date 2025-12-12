package com.example.demo.Controller;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.Dto.RoleRequestDto;
import com.example.demo.Dto.RoleResponseDto;
import com.example.demo.Exception.EntityNotFoundException;
import com.example.demo.Service.RoleService;

@RestController
@RequestMapping("/api/roles")
@CrossOrigin("http://localhost:3000/")
public class RoleController {
	
	@Autowired
    private  RoleService roleService;
    
    @PostMapping
    public ResponseEntity<RoleResponseDto> createRole(@Valid @RequestBody RoleRequestDto role) {
        return ResponseEntity.status(HttpStatus.CREATED).body(roleService.createRole(role));
    }
    

    @GetMapping
    public ResponseEntity<Page<RoleResponseDto>> getAllRoles(@RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(roleService.getAllRoles(page,size));
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<RoleResponseDto> getRole(@PathVariable Long id) throws EntityNotFoundException {
        return ResponseEntity.ok(roleService.getRoleById(id));
    }

    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateRole(@PathVariable Long id, @RequestBody RoleRequestDto role) throws EntityNotFoundException {
        return ResponseEntity.ok(roleService.updateRole(id, role));
    }

    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteRole(@PathVariable Long id) throws EntityNotFoundException {
        return ResponseEntity.ok(roleService.deleteRole(id));
    }
}   