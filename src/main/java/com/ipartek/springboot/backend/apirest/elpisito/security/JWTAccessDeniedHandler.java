package com.ipartek.springboot.backend.apirest.elpisito.security;

import java.io.IOException;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;



@Component
public class JWTAccessDeniedHandler implements AccessDeniedHandler {



	/*Gestiona un error de acceso denegado (403).
    * @param request que dio lugar a una <code>AccessDeniedException</code>
    * @param response para que el agente de usuario pueda ser informado del error
    * @param accessDeniedException que provocó la invocación
    * @throws IOException en caso de IOException
    * @throws ServletException en caso de ServletException*/
	
	//Su propósito principal es:
	//- Devolver una respuesta adecuada para indicar que, aunque estés auténticado, el recurso no es
	//accesible para tu grado de ROL
	
	//403 Forbidden --> autenticación sin permisos  --> AccessDeniedHandler
	//403 --> Sé quién eres, pero no puedes...
	
	//Flujo en un 403
	//Request --> JWTFilter --> Authenticacio (OK) --> Authorization (permisos insuficientes) --> AccessDeniedHandler  --> 403 Forbidden
	
	@Override
	public void handle(
			HttpServletRequest request, 
			HttpServletResponse response,
			AccessDeniedException accessDeniedException) throws IOException, ServletException {
		
		
		response.sendError(HttpServletResponse.SC_FORBIDDEN,"Petición no autorizada. No tienes permisos para utilizar el recurso");
		
	}
	
}
