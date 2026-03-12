package com.ipartek.springboot.backend.apirest.elpisito.exceptions;

import java.nio.file.FileAlreadyExistsException;
import java.nio.file.FileSystemException;
import java.nio.file.NoSuchFileException;
import java.time.LocalDateTime;

import org.hibernate.exception.ConstraintViolationException;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import com.ipartek.springboot.backend.apirest.elpisito.dtos.ErrorResponseDTO;

import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.http.HttpServletRequest;



//¿Una aplicación Spring puede tener varios @RestControllerAdvice?: la respuesta es si.
//No solo puede tener varios sino que además está recomendado. Es buena práctica tener un
//@RestControllerAdvice general y tener otros más especializados (dependiendo de nuestra aplicación)
//Cuando se produce una excepción y se encuentra con un @RestControllerAdvice la excepción se salta
//el stack-trace y pasa a ser gestionada por él automáticamente.
//Si tenemos varios, ¿cual se llama el primero y en qué orden?. Para esto existe una anotación
//complementaria llamada @Order en la que estableceremos el orden de llamada @Order(1)
//¿Podríamos tener una excepcion, en concreto, tratada en varios @RestControllerAdvice?: en teoría
//si, pero existe una norma de buena práctica que dice que no debemos duplicar handlers.

//Spring Security (API de Spring especializada en seguridad) no envía excepciones a @RestControllerAdvice.

//Las excepciones que se produzcan en general en nuestra aplicación y no estén gestionadas por SpringSecurity 
//ejemplo: excepciones en Controladores, Servicios son enviadas automáticamente aquí...


@RestControllerAdvice
public class ApiExceptionHandler {
	
	//ESTE ES EL CONTROLADOR GLOBAL (SOLO TENEMOS 1) DE ERRORES. SUS MÉTODOS SON INVOCADOR AUTOMÁTICAMENTE
	//POR SPRING CUANDO SE PRODUCE UNA EXCEPTION SALTÁNDOSE LA CADENA "STACK TRACE"
	
	//Si se produce una excepción el flujo es el siguiente:
	//cliente --> Middlewares --> Controladores --> Servicios (se produce la excepción aquí por ejemplo) --> @RestControllerAdvice --> cliente
	
	//Si todo va bien el flujo sería éste:
	//cliente --> Middlewares --> Controladores --> Servicios --> Repositorio --> BBDD --> Repositorio --> Servicio --> Controladores --> cliente
	
	
	private ResponseEntity<ErrorResponseDTO> build(HttpStatus status, String mensaje, Exception ex,  HttpServletRequest req){
		
		
		ErrorResponseDTO errorResponseDTO = new ErrorResponseDTO(
				LocalDateTime.now(), 
				status.value(), 
				status.getReasonPhrase(), 
				mensaje, 
				ex.getMessage(),
				req.getRequestURI()
				);
		
		return ResponseEntity.status(status).body(errorResponseDTO);
					
		
	}
	
	//JPA + HIBERNATE
	//Intentamos insertar un registro con un campo inexistente relacionado con otra tabla
	//Ejemplo (Violación de una clave foránea FK) error por integridad relacional
	//Ejemplo: tenemos una imagen y queremos subirla al servidor y queremos relacionarla con un inmueble cuyo id no existe (rompemos la integradad relacional de la tabla)
	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<ErrorResponseDTO> dataIntegrityViolation( DataIntegrityViolationException ex,HttpServletRequest req ){
		
		String elMensaje = "Estás intentando hace una anotación en la BBDD que rompe su integridad relacional";
		return build(HttpStatus.CONFLICT,elMensaje,ex,req); //409
		
	}
	
	
	
	//JPA + HIBERNATE
	//Intentamos actualizar un objeto de una tabla y el id de ese objeto no existe
	@ExceptionHandler(EmptyResultDataAccessException.class)
	public ResponseEntity<ErrorResponseDTO> emptyResultDataAccess(EmptyResultDataAccessException ex,HttpServletRequest req){
		
		String elMensaje = "Estás intentado actualizar un item inexistente en la BBDD";
		return build(HttpStatus.NOT_FOUND,elMensaje,ex,req); //404
		
	}
	

	
	//JPA + HIBERNATE
	//Pasamos un formato incorrecto (2023    -    31 -12)
	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<ErrorResponseDTO> constrainViolation(ConstraintViolationException ex, HttpServletRequest req){
		
		String elMensaje = "Estás intentendo crear un registro en la BBDD con formato incorrecto";
		return build(HttpStatus.BAD_REQUEST,elMensaje,ex,req); //400
		
	}
	
	//JPA + HIBERNATE
	//Intentamos hacer registros en la BBDD que exceden su rango, longitud...
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<ErrorResponseDTO> illegalArgument(IllegalArgumentException ex, HttpServletRequest req){
		
		String elMensaje = "Estás intentendo crear o modificar un registro en la BBDD que excede por tamaño, longitud o rango";
		return build(HttpStatus.BAD_REQUEST,elMensaje,ex,req); //400
		
	}
	
	
	//JPA + HIBERNATE
	//BBDD caida (no confundir con API caída. Si la API está caída no puede devolver nada!!!)
	@ExceptionHandler(DataAccessResourceFailureException.class)
	public ResponseEntity<ErrorResponseDTO> dataAccessResourceFailure(DataAccessResourceFailureException ex,HttpServletRequest req){
		
		String elMensaje = "Estás intentado actualizar un item inexistente en la BBDD";
		return build(HttpStatus.SERVICE_UNAVAILABLE,elMensaje,ex,req); //503
		
	}
	
	//JPA + HIBERNATE
	//No se ha encontrado la entidad en la BBDD (registro etc) por ejemplo en un findById (hibernate no lanza la excepción)
	@ExceptionHandler(EntityNotFoundException.class)
	public ResponseEntity<ErrorResponseDTO> entityNotFound(EntityNotFoundException ex,HttpServletRequest req){
		
		String elMensaje = "Estás intentado acceder a una tabla o a un registro que no existe en la BBDD";
		return build(HttpStatus.SERVICE_UNAVAILABLE,elMensaje,ex,req); //503
		
	}
	
	
	//JPA + HIBERNATE
	//Estás intentando llamar a un método pasándole argumentos no permitidos. Un email mal formado
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorResponseDTO> methodArgumentNotValidException(MethodArgumentNotValidException ex,HttpServletRequest req){
		
		String elMensaje = "El dato que estás utilizar tiene un formato no válido";
		return build(HttpStatus.BAD_REQUEST,elMensaje,ex,req); //400
		
	}
	
	
	//FILE
	//Estamos intentando crear un archivo (jpg, pdf...) en nuestro directorio de archivos (mediafiles)
	//y ya existe
	@ExceptionHandler(FileAlreadyExistsException.class)
	public ResponseEntity<ErrorResponseDTO> fileAlreadyExists(FileAlreadyExistsException ex, HttpServletRequest req){
		
		String elMensaje = "Estás intentendo almacenar un archivo cuyo nombre ya existe";
		return build(HttpStatus.INTERNAL_SERVER_ERROR,elMensaje,ex,req); //500
		
	}
	
	//FILE
	//Puede ocurrir si algún componente intermedio de una ruta (uri) no existe y el sistema no encuentra el recurso
	@ExceptionHandler(NoSuchFileException.class)
	public ResponseEntity<ErrorResponseDTO> noSuchFile(NoSuchFileException ex, HttpServletRequest req){
		
		String elMensaje = "Estás intentendo acceder a un archivo cuya ruta no existe";
		return build(HttpStatus.INTERNAL_SERVER_ERROR,elMensaje,ex,req); //500
		
	}
	
	
	//FILE
	//Error generico del sistema de archivos (disco lleno, archivo corrupto...)
	@ExceptionHandler(FileSystemException.class)
	public ResponseEntity<ErrorResponseDTO> fileSystem(FileSystemException ex, HttpServletRequest req){
		
		String elMensaje = "Estás intentendo acceder a un archivo cuya ruta no existe";
		return build(HttpStatus.INTERNAL_SERVER_ERROR,elMensaje,ex,req); //500
		
	}
	
	
	
	//JPA + HIBERNATE
	//La ponemos la úlima porque es muy genérica
	//Es un error muy genérico. No es un error de la capa de negocio sino de la capa de persistencia (BBDD)
	//Se produciría cuando estamos intentando utilizar (borrar, modificar...) un recurso en la BBDD y se produce
	//un error cuya causa no es, por ejemplo, que el recurso no exista sino mas bien un error de la BBDD
	@ExceptionHandler(DataAccessException.class)
	public ResponseEntity<ErrorResponseDTO> dataAccess( DataAccessException ex,HttpServletRequest req ){
		
		String elMensaje = "Fallo al intentar acceder a la BBDD.";
		return build(HttpStatus.INTERNAL_SERVER_ERROR,elMensaje,ex,req); //500
		
	}
	

	//HTTP
	//Estamos llamando a un end point que no existe
	@ExceptionHandler(HttpRequestMethodNotSupportedException.class)
	public ResponseEntity<ErrorResponseDTO> httpRequestMethodNotSupported( HttpRequestMethodNotSupportedException ex,HttpServletRequest req ){
		
		String elMensaje = "El verbo HTTP que está utilizando no está permitido o no está vinculado a un end point que probablemente exista";
		return build(HttpStatus.METHOD_NOT_ALLOWED,elMensaje,ex,req); //405
		
	}
	
	
	@ExceptionHandler(NoResourceFoundException.class)
	public ResponseEntity<ErrorResponseDTO> noResourceFound( NoResourceFoundException ex,HttpServletRequest req ){
		
		String elMensaje = "El end point o el recurso al que estás intentando acceder no existe";
		return build(HttpStatus.NOT_FOUND,elMensaje,ex,req); //404
		
	}
	
	

	
	
	///////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//PERSONALIZADAS
	//////////////////////////////////////////////////////////////////////////////////////////////////////////////
	
	@ExceptionHandler(FileStorageException.class)
	public ResponseEntity<ErrorResponseDTO> fileException( FileStorageException ex,HttpServletRequest req ){
		
		String elMensaje = "No ha sido posible subir el recurso físicamente al servidor";
		return build(HttpStatus.NOT_FOUND,elMensaje,ex,req); //404
		
	}
	
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponseDTO> ResourceNotFound(ResourceNotFoundException ex,HttpServletRequest req){
		
		String elMensaje = "Estás intentado acceder a un archivo físico que no existe";
		return build(HttpStatus.NOT_FOUND,elMensaje,ex,req); //404
		
	}
	
	
}
