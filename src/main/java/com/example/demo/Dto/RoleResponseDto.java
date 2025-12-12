package com.example.demo.Dto;



import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import com.example.demo.Entity.Role;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoleResponseDto {

    private Long id;

    private String roleName;

    private List<String> permissions;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy HH:mm")
    private LocalDateTime createdAt;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy HH:mm")
    private LocalDateTime updatedAt;
    
    // Constructor that converts Entity → DTO
    public RoleResponseDto(Role role) {

        this.id = role.getId();
        this.roleName = role.getRoleName();
        this.createdAt = role.getCreatedAt();
        this.updatedAt = role.getUpdatedAt();

        //  Convert List<Permissions enum> → List<String>
        this.permissions = role.getPermissions()
                .stream()
                .map(Enum::name)     
                .collect(Collectors.toList());
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getRoleName() {
		return roleName;
	}

	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}

	public List<String> getPermissions() {
		return permissions;
	}

	public void setPermissions(List<String> permissions) {
		this.permissions = permissions;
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
