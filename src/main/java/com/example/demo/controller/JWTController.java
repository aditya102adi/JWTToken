package com.example.demo.controller;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/api")
public class JWTController {
	
	private final SecretKey SIGN_KEY = Keys.secretKeyFor(SignatureAlgorithm.HS512);
	
	
	@PostMapping("/generate-token")
	public String generateToke(@RequestParam String name, @RequestParam String role, HttpServletResponse response) {
		
		String token = Jwts.builder() // we are creating a tokens
				.setSubject(name)
				.claim("role", role)
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + 360000))
				.signWith(SIGN_KEY)
				.compact(); // convert the token into String
		
		System.out.println(token);
		
		
		Cookie cookie = new Cookie("authCookie", token); 
		cookie.setHttpOnly(true); // no one will be able to see the cookie [JS cannot access the cookie, only HTTP will be able to access the cookie]
		cookie.setPath("/"); // client will send the cookie
		cookie.setMaxAge(60); // when cookie will expire
		
		response.addCookie(cookie); // sending the cookie to the client 
		
		return "JWT stored inside the cookie";
		
	}
}
