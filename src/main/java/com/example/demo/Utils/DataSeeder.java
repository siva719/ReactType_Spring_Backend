package com.example.demo.Utils;

import java.util.Arrays;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.demo.Entity.Permissions;
import com.example.demo.Entity.Role;
import com.example.demo.Entity.Status;
import com.example.demo.Entity.User;
import com.example.demo.Repository.RoleRepository;
import com.example.demo.Repository.UserRepository;


@Configuration
public class DataSeeder implements CommandLineRunner {
	
	@Autowired
	 private  RoleRepository roleRepository;
	 @Autowired
	 private  UserRepository userRepository;
	 @Autowired
	 private  PasswordEncoder passwordEncoder;
	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		 if (userRepository.count() > 0) {
	            return; // database already seeded
	        }
		 Role adminRole = new Role();
	     adminRole.setRoleName("ADMIN");
	     adminRole.setPermissions(Arrays.asList(Permissions.values()));
	     roleRepository.save(adminRole);
	     
	     User admin = new User();
	     admin.setUserName("Super Admin");
	     admin.setEmail("admin@example.com");
	     admin.setPassword(passwordEncoder.encode("admin123"));
	     admin.setRole(adminRole);
	     admin.setNumber(9701773636L);
	     admin.setStatus(Status.ACTIVE);
	     
	     userRepository.save(admin);

		
	}

}
