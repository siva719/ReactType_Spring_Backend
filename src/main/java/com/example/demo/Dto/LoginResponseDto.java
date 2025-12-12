package com.example.demo.Dto;

import java.util.List;

public class LoginResponseDto {

	private String token;
    private String email;
    private List<String> permissions;
    private String roleName;
    private String userName;
	public LoginResponseDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	public LoginResponseDto(String token, String email, List<String> permissions, String roleName,String userName) {
		super();
		this.token = token;
		this.email = email;
		this.permissions = permissions;
		this.roleName = roleName;
		this.userName =userName;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public List<String> getPermissions() {
		return permissions;
	}
	public void setPermissions(List<String> permissions) {
		this.permissions = permissions;
	}
	public String getRoleName() {
		return roleName;
	}
	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	
    
    
    
    
}
