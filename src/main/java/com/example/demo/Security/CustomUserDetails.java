package com.example.demo.Security;

import java.util.Collection;
import java.util.stream.Collectors;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.example.demo.Entity.User;


public class CustomUserDetails  implements UserDetails{
	
	private final User user;

    public CustomUserDetails(User user) {
        this.user = user;
    }

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		// TODO Auto-generated method stub
		return user.getRole().getPermissions().stream()
		        .map(p -> new SimpleGrantedAuthority(p.getDisplayName()))
		        .collect(Collectors.toList());

	}

	@Override
	public @Nullable String getPassword() {
		// TODO Auto-generated method stub
		 return user.getPassword();
	}

	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		return user.getEmail();
	}

}
