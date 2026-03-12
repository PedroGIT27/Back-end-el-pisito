package com.ipartek.springboot.backend.apirest.elpisito.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ipartek.springboot.backend.apirest.elpisito.entities.Usuario;

//Cuando Spring detecta que una interface extiende de JpaRepository
//interpreta que es un @Repository. Por lo tanto no es obligatorio
//crear la anotación @Repository
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario,Long> {

	
	//Cuando necesitemos que Hibernate implemente métodos que no estén en el JpaRepository
	//(métodos personalizados de nuestra aplicación) podemos utilizar los DERIVED QUERY METHODS
	//El secreto de su utilización está en el NOMBRE DEL MÉTODO (cuando utilicemos DERIVED
	//QUERY METHODS) no podemos poner a los métodos cualquier nombre. Deben seguir unas pautas
	//https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html
	
	List<Usuario> findByActivo(Integer activo);//Este método lo implementa Hibernate siguiendo las pautas de la firma del método
	Optional<Usuario> findByNombre(String nombre);
}
