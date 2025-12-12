package com.example.demo.Entity;

import com.fasterxml.jackson.annotation.JsonValue;

public enum Status {
	  	ACTIVE("Active"),
	    PENDING("Pending"),
	    INACTIVE("Inactive");

	    private final String displayName;

	    Status(String displayName) {
	        this.displayName = displayName;
	    }

	    @JsonValue
	    public String getDisplayName() {
	        return displayName;
	    }
	
}
