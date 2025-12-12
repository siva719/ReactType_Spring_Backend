package com.example.demo.Security;

import java.util.Date;
import java.util.List;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	 @Value("${jwt.secret}")
	 private String secret;

	    @Value("${jwt.expiration-ms}")
	    private long expirationMs;
	    
	    @Value("${jwt.issuer}")
	    private String issuer;
	    
	    private SecretKey getSigningKey() {
	        return Keys.hmacShaKeyFor(secret.getBytes());
	    }
	    
	    public String generateToken(String email, List<String> permissions) {

	        return Jwts.builder()
	                .setSubject(email) 
	                .claim("permissions", permissions) 
	                .setIssuer(issuer)
	                .setIssuedAt(new Date())
	                .setExpiration(new Date(System.currentTimeMillis() + expirationMs))
	                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
	                .compact();
	    }
	    
	    private Jws<Claims> parseToken(String token) {
	        return Jwts.parserBuilder()
	                .setSigningKey(getSigningKey())
	                .requireIssuer(issuer)
	                .build()
	                .parseClaimsJws(token);
	    }
	    
	    public String getEmailFromToken(String token) {
	        return parseToken(token).getBody().getSubject();
	    }
	    
	    @SuppressWarnings("unchecked")
	    public List<String> getPermissions(String token) {
	        return (List<String>) parseToken(token).getBody().get("permissions");
	    }
	    
	    
	    public boolean isTokenValid(String token) {
	        
	            parseToken(token);
	            return true;
	        
	    }

}
