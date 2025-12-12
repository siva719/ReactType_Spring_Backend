package com.example.demo.Dto;



import jakarta.validation.constraints.*;
import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class UserRequestDto {
	 @NotBlank(message = "Name cannot be empty")
	    @Size(min = 3, max = 50, message = "Name must be between 3–50 characters")
	    private String name;

	    @NotBlank(message = "Email cannot be empty")
	    @Email(message = "Invalid email format")
	    private String email;

	    @NotBlank(message = "Password cannot be empty")
	    @Size(min = 6, max = 20, message = "Password must be 6–20 characters")
	    private String password;

	    @NotNull(message = "Mobile number cannot be empty")
	    private Long mobile;

//	    @NotNull(message = "Role ID is required")
	    private Long roleId;

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public String getPassword() {
			return password;
		}

		public void setPassword(String password) {
			this.password = password;
		}

		public Long getMobile() {
			return mobile;
		}

		public void setMobile(Long mobile) {
			this.mobile = mobile;
		}

		public Long getRoleId() {
			return roleId;
		}

		public void setRoleId(Long roleId) {
			this.roleId = roleId;
		} 
	    
	    

}
