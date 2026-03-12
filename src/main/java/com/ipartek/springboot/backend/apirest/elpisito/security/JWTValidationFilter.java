package com.ipartek.springboot.backend.apirest.elpisito.security;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JWTValidationFilter extends OncePerRequestFilter{
	
	
	@Autowired
	private JWTService jwtService;

	@Override
	protected void doFilterInternal(
			HttpServletRequest request, 
			HttpServletResponse response, 
			FilterChain filterChain) throws ServletException, IOException {
		
		
		if(request.getCookies() != null) {
			
			for( Cookie cookie  : request.getCookies() ) {
				
				if("access_token".equals(cookie.getName())) {
					
					
					try {
						Claims claims = jwtService.getClaims(cookie.getValue());
						String username = claims.getSubject();
						String rol = claims.get("rol",String.class);
						 
						UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
								username, 
								null, 
								List.of(new SimpleGrantedAuthority(rol)));
						
						SecurityContextHolder.getContext().setAuthentication(auth);
						
					} catch (Exception e) {
						
						SecurityContextHolder.clearContext();
						
					}//end try
						
				}//end if
							
			}//end for
						
		}//end If
		
		filterChain.doFilter(request, response); //aquí llamamos al siguiente filtro
			
	}// end doFilterInternal

}// end Class
