package com.studentrest.demo.security;

import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Component
public class JwtUtil {
	
	String SECRET="ilovejavailovejavailovejavailovejavailovejavailovejavailovejavailovejavailovejavailovejavailovejavailovejava";
public String generateToken(String email)
{
	return  Jwts.builder()
			.setSubject(email)
			.setIssuedAt(new Date())
			.setExpiration(new Date(System.currentTimeMillis()+1000*60*60))
			.signWith(SignatureAlgorithm.HS256,SECRET)
			//1000= millisec => 1sec
			//60= 60sec => 1min
			//60- 60 mins => 1hr
			/*HMAC using SHA
			 * hash based message
			 * secur hash algorithm
			 */
			.compact();
}

public boolean validateToken(String token)
{
	try
	{
		Jwts.parser()
		.setSigningKey(SECRET)
		.parseClaimsJws(token);
		return true;
		
	}
	catch(Exception e)
	{	
		return false;
		
	}
}
}
