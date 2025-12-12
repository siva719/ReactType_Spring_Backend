package com.example.demo.Security;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
	
	private final JwtUtil jwtUtils;

    public JwtAuthenticationFilter(JwtUtil jwtUtils) {
        this.jwtUtils = jwtUtils;
    }

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		String authHeader = request.getHeader("Authorization");
		
		if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }
		
		 String token = authHeader.substring(7);
		 
		 if (!jwtUtils.isTokenValid(token)) {
	            filterChain.doFilter(request, response);
	            return;
	        }

		 
		 if(token !=null && SecurityContextHolder.getContext().getAuthentication()==null) {
			 
			 String email = jwtUtils.getEmailFromToken(token);
		     List<String> permissions = jwtUtils.getPermissions(token);
		     var authorities = permissions.stream()
		                .map(p -> new org.springframework.security.core.authority.SimpleGrantedAuthority(p))
		                .collect(Collectors.toList());
		     
		     UsernamePasswordAuthenticationToken authentication =
		                new UsernamePasswordAuthenticationToken(email, null, authorities);
		     
		     authentication.setDetails(
		                new WebAuthenticationDetailsSource().buildDetails(request)
		        );
		     
		     SecurityContextHolder.getContext().setAuthentication(authentication);
		     filterChain.doFilter(request, response);

			}
		}
		
	}

