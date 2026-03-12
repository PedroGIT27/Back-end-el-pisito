package com.ipartek.springboot.backend.apirest.elpisito.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ipartek.springboot.backend.apirest.elpisito.dtos.UsuarioDTO;
import com.ipartek.springboot.backend.apirest.elpisito.entities.Usuario;
import com.ipartek.springboot.backend.apirest.elpisito.mappers.UsuarioMapper;
import com.ipartek.springboot.backend.apirest.elpisito.repositories.UsuarioRepository;

import jakarta.persistence.EntityNotFoundException;



@Service
public class UsuarioServiceImpl{

	//Una de las principales características que puede tener un @Service
		//es que casi todos sus atributos pueden ser repositorios
		
		
		//UsuarioRepository tiene todos los métodos de JpaRepository (mas los suyos)
		//implementados por HIBERNATE
		//¿Dónde ha hecho Hibernate la implementación?: en el contexto de Spring
		//En el contexto de Spring, Hibernate ha creado una clase implementadora (una clase anónima)
		//y en esa implementación ha puesto toda la lógica SQL 
		@Autowired
		private UsuarioRepository usuarioRepository;
		
		@Autowired
		private UsuarioMapper usuarioMapper;
		
		
		@Autowired
		private PasswordEncoder passwordEncoder;
		
		
		
		public List<UsuarioDTO> findAll() {
			
			List<Usuario> usuarios = usuarioRepository.findAll();
			
			return usuarioMapper.toDtoList(usuarios);
		}

		
		public List<UsuarioDTO> findAllActive() {
			//¿Está haciendo la API (Servidor) un trabajo que debería estar haciendo
			//la BBDD ? Si. ¿Debería estarlo haciendo?: No
			//Estamos sobrecargando el Servidor con una tarea en la que no está especializado
			//En resumen un motor de BBDD haría este trabajo de una manera más rápida y eficiente
			//¿Deberíamos utilizar "Derived Query Mathods" ?: Si
		
			
			/*return findAll().stream()
			 .filter( u -> u.getActivo()==1)
			 .toList();*/
			
			List<Usuario> usuarios = usuarioRepository.findByActivo(1);
			return usuarioMapper.toDtoList(usuarios);
			
			
		}
		
		//Este método trabaja con el UsuarioMapper. Recibe un Usuario de cliente (generalemente incompleto)
		//y evita que los null que llegan de cliente no sobrescriban esos campos en la BBDD
		public Usuario completaUsuarioRequestRespetandoNulls(Usuario usuarioRequest) {
			
			
			Usuario usuarioBD = usuarioRepository.findById(usuarioRequest.getId()).orElseThrow(() -> new EntityNotFoundException("El usuario con id " + usuarioRequest.getId() + " no existe y no ha sido posible hacer el update"));
		
			//magia MapStruct: solo copia los No null
		    usuarioMapper.updateUsuarioFromDto(usuarioRequest, usuarioBD);
		    
		    return usuarioBD;//completo y modificado respetando lo no modificado
		
		}

		
		
		
		public UsuarioDTO save(Usuario t) {
			
			//Este método recibe un Usuario 
			//Si el usuario que recibimos tiene id,
			//hibernate considera que estamos haciendo un update
			//Si el usuario que recibimos no tiene id, hibernate
			//considera que estamos haciendo un create
			//Podemos concluir que el JpaRepository solo tiene
			//un método save para ambas taréas
			
			//Aqui llegan todos los datos del Usuario (entre ellos el password sin hashear
			//¿Sería este un buen sitio para hashear el password antes de escribirlo en la BBDD?
			//Si. Este sería el lugar indicado
			
			//Si el usuario llega sin id es que estoy creando un usuario
			//Si llega con id estoy modificándo el usuario
			t.setPasswordOpen(t.getPassword());
			
			t.setPassword(passwordEncoder.encode(t.getPassword()));
			
			//DataIntegrityViolationException (campos unique)
			Usuario usuario =  usuarioRepository.save(t);
			
			return  usuarioMapper.toDto(usuario);
			 
			
		}

		
		
		
		public UsuarioDTO findById(Long id) {
			
			//El findById recibe un Optional<Usuario>. Si la BBDD devuelve un Optional con un Usuario
			//dentro, el método devuelve el Usuario. Si dentro del Optional hay null se lanza una excepción
			//y el método, lógicamente, no devuelve nada al controlador
			Usuario usuario =  usuarioRepository.findById(id).orElseThrow( () -> new EntityNotFoundException("El usuario con id " + id + " no existe"));
		
			return  usuarioMapper.toDto(usuario);
		}
		
		
		//Este método lo usamos para búsquedas por nombre en general
		public UsuarioDTO findByName(String nombre) {
			
	
			Usuario usuario =  usuarioRepository.findByNombre(nombre).orElseThrow( () -> new EntityNotFoundException("El usuario con nombre " + nombre + " no existe"));
		
			return  usuarioMapper.toDto(usuario);
		}
		
		
	
		
		
	
		public UsuarioDTO deleteById(Long id) {
			
			
			Usuario usuario = usuarioRepository.findById(id).orElseThrow( () -> new EntityNotFoundException("El usuario con id " + id + " que estás intentando eliminar no existe"));
			
			usuarioRepository.deleteById(id);//DataAccessException (EmptyResultDataAccessException que hereda de DataAccessException)
			
			return  usuarioMapper.toDto(usuario);
		}
	
	
	
}
