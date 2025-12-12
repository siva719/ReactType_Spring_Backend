package com.example.demo.Entity;


import com.fasterxml.jackson.annotation.JsonValue;

public enum Permissions {

    // TASK PERMISSIONS 
    TASK_CREATE("Task Create"),
    TASK_VIEW("Task View"),
    TASK_UPDATE("Task Update"),
    TASK_DELETE("Task Delete"),
    TASK_LIST("Task List"),
    // USER PERMISSIONS 
    USER_CREATE("User Create"),
    USER_VIEW("User View"),
    USER_UPDATE("User Update"),
    USER_DELETE("User Delete"),
    USER_ACTIVATE("User Activate"),
    USER_ASSIGN_ROLE("User Assign Role"),
    USER_LIST("User List"),
    //  ROLE PERMISSIONS 
    ROLE_CREATE("Role Create"),
    ROLE_VIEW("Role View"),
    ROLE_UPDATE("Role Update"),
    ROLE_DELETE("Role Delete"),
	ROLE_LIST("Role List");
    private final String displayName;

    Permissions(String displayName) {
        this.displayName = displayName;
    }

    @JsonValue
    public String getDisplayName() {
        return displayName;
    }
}
