package com.ipartek.springboot.backend.apirest.elpisito.controllers;



import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ipartek.springboot.backend.apirest.elpisito.dtos.UsuarioDTO;
import com.ipartek.springboot.backend.apirest.elpisito.entities.Usuario;

import com.ipartek.springboot.backend.apirest.elpisito.services.UsuarioServiceImpl;

@RestController
@RequestMapping("/api")
public class UsuarioRestController {
	
	//Una de las características mas significativas de un controlador
		//es que sus atributos pueden ser servicios
		
		//Cuando un controlador recibe los datos de un servicio (no se ha producido ninguna
		//excepcion) LA API ENVÍA SIEMPRE POR DEFECTO un 200 al cliente
		//Pero si queremos personalizar la respuesta: 200, 201...202 también podremos hacerlo
		//Solo los controladores devuelven códigos status 200, 201...etc (todo va bien)
		//¿Qué sucede si se produce una excepción en el servicio que invocamos?: en este caso
		//vamos a tenen una o varias clases anotadas como @RestControllerAdvice que son las encar
		//gadas de devolver los errores al cliente (Son "exceptions handlers")
		
		//NO UTILIZAR NUNCA try/catch en los Controladores
		
		@Autowired
		private UsuarioServiceImpl usuarioService;
		
		
		@GetMapping("/usuarios")
		public ResponseEntity<List<UsuarioDTO>> findAll(){
			
			 
			return ResponseEntity.ok(usuarioService.findAll() );//200
			
		}
		
		
		
		@GetMapping("/usuarios-activos")
		public ResponseEntity<List<UsuarioDTO>> findAllActive(){
			

					 
			return ResponseEntity.ok(usuarioService.findAllActive() );//200
			
			
		}
		
		
		
		@GetMapping("/usuario/{id}")
		public ResponseEntity<UsuarioDTO> findById(@PathVariable Long id) {
			
			
			return ResponseEntity.status(HttpStatus.OK).body( usuarioService.findById(id) );
			
		}
		
		
		@PostMapping("/usuario")
		public  ResponseEntity<UsuarioDTO> create(@RequestBody Usuario usuario) {
			

			return ResponseEntity.status(HttpStatus.CREATED).body( usuarioService.save(usuario));
			
		}
		
		
		@PutMapping("/usuario")
		public ResponseEntity<UsuarioDTO> update(@RequestBody Usuario usuario) {
			
			
			//usuarioCompleto es un Usuario con todos los datos con las modificaciones incorporadas
			Usuario usuarioCompleto = usuarioService.completaUsuarioRequestRespetandoNulls(usuario);
						
			UsuarioDTO usuarioDTO =  usuarioService.save(usuarioCompleto);
			return ResponseEntity.status(HttpStatus.CREATED).body(usuarioDTO);
		}
		
		
		
		@DeleteMapping("/usuario/{id}")
		public ResponseEntity<UsuarioDTO> deleteById(@PathVariable Long id ) {
			
		
			return ResponseEntity.ok( usuarioService.deleteById(id) );//200
			
		}
		
		/*@PostMapping("/me")
		public ResponseEntity<UsuarioDTO> me(@AuthenticationPrincipal UserDetails usuario){
			
			//TAMBIÉN PODEMOS HACERLO DE ESTA FORMA (ATENCIÓN PORQUE EL OBJETO QUE RECIBIMOS NO ES UN OBJETO Usuario
		}*/
		
		
		@GetMapping("/me")
		public ResponseEntity<UsuarioDTO> me(Authentication authentication){
			
			/*
			 Spring Security inyecta automáticamente el objeto Authentication del Usuario que está haciendo la petición
			 ¿Cómo sabe Spring Security quien está llamando al EndPoint "me"
			 
			 Antes (incluso) de que el método "me" se ejecute qué ocurre:
			 1) El request pasa primero por los filtros de Spring Security
			 Ya sabemos que Spring Security tiene una cadena de filtos (Security Filter Chain) que intercepta la petición Http.
			 Estos filtros leen el token, lo validan y si es válido se crea un objeto Authentication y lo guarda en el Security Context
			 
			 Request -> Filters de Spring Security -> Authentication -> Security Context -> Controller
			 
			 ¿Qué hace Spring "por debajo"
			 Authentication auth = SecurityContextHolder.getContext().getAuthentication();
			 
			 ¿Qué contiene Authentication?
			 authentication.getName()  --> username
			 authentication.getPrincipal() --> el usuario (UserDetails)
			 authentication.getAuthorities() --> rol o roles (Realmente roles porque es un List)(ROLE_ADMIN, ROLE_USER, ROLE_SUPERADMIN)
			 authentication.isAuthenticated() --> true o false
			 
			 ¿Qué sucece si no hay Authenticacion?
			 authentication será null
			 y el End Point "me" ni siquiera va a ser llamado puesto que ya habremos lanzado un 401 (o un 403)
			 
			 
			 RESUMEN:
			 1) Spring Security intercepta la request con filtros
			 2) Autentica (token recibido) (implica que se cual es el usuario)
			 3) Guarda el usuario en el SecurityContext
			 4) Lo inyecta dentro del objeto Authentication en el EndPoint "me"
			 
			 * */
			
			if(authentication == null || !authentication.isAuthenticated()) {
				
				/*Map<String,String> response = new HashMap<>();
				response.put("mensaje","El usuario no está autenticado");
				
				
				return ResponseEntity.ok()
						.body(new JWTResponse(response));*/
				
			return ResponseEntity.ok( new UsuarioDTO(null, null, null, null) );//200
				
			}
			
			//Si llegamos aquí es que el objeto authentication no es null o el usuario está autenticado
			return ResponseEntity.ok( usuarioService.findByName(authentication.getName()) );//200
			
			
		}


}
