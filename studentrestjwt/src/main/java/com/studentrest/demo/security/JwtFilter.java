package com.studentrest.demo.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter  extends OncePerRequestFilter {
	@Autowired
	JwtUtil jwtUtil;
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		
		String path= request.getRequestURI();
		
		if(path.equals("/auth/signin")||path.equals("/auth/signup"))
		{
			filterChain.doFilter(request, response);
			return;
		}
		

	String	authHeader= request.getHeader("Authorization");
		//Bearer fsdfhsdfhsdfhfskdhfsdkfhsdkfhsdfhksdfkd
	     
	if(authHeader==null || !authHeader.startsWith("Bearer "))
	{
		response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		return;
	}
	System.out.println("my token is: "+authHeader);
	String token= authHeader.substring(7);

	if(!jwtUtil.validateToken(token))
	{
		response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		return;
	}
	
	filterChain.doFilter(request, response);
	
	
	}

	
}
