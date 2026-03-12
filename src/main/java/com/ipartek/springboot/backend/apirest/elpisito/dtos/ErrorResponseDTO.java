package com.ipartek.springboot.backend.apirest.elpisito.dtos;

import java.time.LocalDateTime;

public record ErrorResponseDTO(LocalDateTime timeStamp, int status, String error, String mensaje,String message, String path ) {
	
	//RECORDS
	//Los records fueron implementados en Java 16 que sirven para crear clases INMUTABLES
	//Los records son unas clases especiales pensadas para transportar datos (data carriers)
	//Evitan escribir mucho código repetitivo como:
	//1) constructores
	//2) getters (no tienen setters al se objetos inmutables)
	//3) equals()
	//4) hashCode()
	//5) toString()
	
	//DTOs
	//Un DTO (Data Transfer Object) sirve para separar las capas de una aplicación
	//especialmente la capa de presentación de una API Rest de la capa de datos (entidades de la BBDD)
	//Esto se logra creando clases simples (generalmente Records) que representen los datos que necesitamos
	//transferir, evitando exponer la estructura interna de las entidades de negocio al exterior.
	
	//¿Para qué sirve un DTO en Spring?
	//1) SEPARACIÓN DE RESPONSABILIDADES:
	//permite que las distintas capas de una aplicación tengan distintas responsabilidades y no dependan
	//indirectamente unas de otras.
	//2) FLEXIBILIDAD Y CONTROL:
	//un DTO puede contener solo los datos necesarios para cada operación específica evitando exponer información
	//sensible o irrelevante de las entidades de la BBDD.
	//3) TRANSFERENCIA DE DATOS SIMPLIFICADA:
	//facilita la transferencia de datos entre las distintas partes de la aplicación (cliente-servidor) en volumen
	//haciendo este proceso más ligero.
	//4) MEJORA EL RENDIMIENTO:
	//al enviar menos datos en una sola respuesta se puede reducir el tráfico en la red y mejorar el rendimiento
	//de la aplicación.
	//5) FACILITA LA REUTILIZACIÓN DE CÓDIGO:
	//los DTOs pueden ser reutilizados en diferentes partes de la aplicación que requieran los mismos datos.
	//6) PROTECCIÓN DE ENTIDADES:
	//los DTOs ayudan a protener las entidades de la BBDD de cambios no deseados o de exposición a capas externas.
	
	

}
