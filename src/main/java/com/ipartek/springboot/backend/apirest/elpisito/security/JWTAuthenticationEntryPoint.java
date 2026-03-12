package com.ipartek.springboot.backend.apirest.elpisito.security;

import java.io.IOException;

import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JWTAuthenticationEntryPoint implements AuthenticationEntryPoint {

	//401
	//Recibimos la request (petición del cliente) e intercepta todos los pasos posteriores en el caso de que 
	//se produzca una IOException o una ServletException
	
	//Lo utilizamos para manejar solicitudes no autenticadas
	
	//Spring Security lo invoca cuando 
	//1) un usuario no autenticado intenta acceder a una URI que está protegida
	//2) no se ha proporcionado un token valido (en aplicacione JWT)
	
	//Su propósito es 
	//1) devolver una respuesta adecuada para indicar que el recurso necesita autenticación
	//por ejemplo en apliciones web tradicionales redirigir al usuario a la página de login (nosotros lo haremos en Angular)
	
	//Flujo en un 401
	//Request --> JWTFilter --> Authenticacion (NO) --> AuthenticationEntryPoint  --> 401 Unauthorized
	
	
	@Override
	public void commence(
			HttpServletRequest request, 
			HttpServletResponse response,
			AuthenticationException authException) throws IOException, ServletException {
		
		
		response.sendError(HttpServletResponse.SC_UNAUTHORIZED,"Petición no autorizada. El usuario necesita autenticación");
		
	}
	
	

}
