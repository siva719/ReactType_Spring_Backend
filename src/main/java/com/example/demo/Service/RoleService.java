package com.example.demo.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.example.demo.Dto.RoleRequestDto;
import com.example.demo.Dto.RoleResponseDto;
import com.example.demo.Entity.Permissions;
import com.example.demo.Entity.Role;
import com.example.demo.Exception.EntityNotFoundException;
import com.example.demo.Repository.RoleRepository;

@Service
public class RoleService {

    @Autowired
    private RoleRepository roleRepository;

    // Helper: Find Role or throw exception
    private Role findRole(Long id) throws EntityNotFoundException {
        return roleRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Role not found with id: " + id));
    }

    // Helper: Convert String permissions -> Enum List
    private List<Permissions> mapPermissions(List<String> permissions) {
        return permissions.stream()
                .map(p -> {
                    try {
                        return Permissions.valueOf(p.toUpperCase());
                    } catch (IllegalArgumentException e) {
                        throw new IllegalArgumentException("Invalid permission: " + p);
                    }
                })
                .collect(Collectors.toList());
    }

    // Create Role
    public RoleResponseDto createRole(RoleRequestDto dto) {
        Role role = new Role();
        role.setRoleName(dto.getRoleName());
        role.setPermissions(mapPermissions(dto.getPermissions()));

        return new RoleResponseDto(roleRepository.save(role));
    }

    // Get Role by ID
    public RoleResponseDto getRoleById(Long id) throws EntityNotFoundException {
        return new RoleResponseDto(findRole(id));
    }

    // Update Role
    public RoleResponseDto updateRole(Long id, RoleRequestDto dto) throws EntityNotFoundException {
        Role role = findRole(id);

        role.setRoleName(dto.getRoleName());
        role.setPermissions(mapPermissions(dto.getPermissions()));

        return new RoleResponseDto(roleRepository.save(role));
    }


    // Delete Role
    public String deleteRole(Long id) throws EntityNotFoundException {
        Role role = findRole(id);
        roleRepository.delete(role);
        return "Role deleted successfully with id: " + id;
    }

    // Get all roles
    public Page<RoleResponseDto> getAllRoles(int page, int size) {
        return roleRepository.findAll(PageRequest.of(page, size))
                .map(RoleResponseDto::new);
    }
}
