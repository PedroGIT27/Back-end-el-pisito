package com.ipartek.springboot.backend.apirest.elpisito.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ipartek.springboot.backend.apirest.elpisito.entities.Tematica;

import com.ipartek.springboot.backend.apirest.elpisito.repositories.TematicaRepository;

import jakarta.persistence.EntityNotFoundException;


@Service
public class TematicaServiceImpl implements GeneralService<Tematica> {
	
	@Autowired
	private TematicaRepository tematicaRepository;

	@Override
	public List<Tematica> findAll() {
		return tematicaRepository.findAll();
	}

	@Override
	public List<Tematica> findAllActive() {
		return tematicaRepository.findByActivo(1);
	}

	@Override
	public Tematica save(Tematica t) {
		return tematicaRepository.save(t);
	}

	@Override
	public Tematica findById(Long id) {
		return tematicaRepository.findById(id).orElseThrow( () -> new EntityNotFoundException("La temática con id " + id + " no existe"));
	}

	@Override
	public Tematica deleteById(Long id) {
	Tematica tematica = tematicaRepository.findById(id).orElseThrow( () -> new EntityNotFoundException("La temática con id " + id + " que estás intentando eliminar no existe"));
		
		tematicaRepository.deleteById(id);//DataAccessException (EmptyResultDataAccessException que hereda de DataAccessException)
		
		return tematica;
	}
	
	
	//¿Cuando utilizamos @Transactional?
	//Cuando queramos que un método utilice una "transacción" (en nuestro caso desactualizarTodasMenosUna())
	//Una transacción implica múltiples cambios en una BBDD (puede ser en una o varias tablas) 
	//Un proceso transaccional garantiza las propiedades ACID 
	//-Atomicidad
	//-Consistencia
	//-Aislamiento
	//-Durabilidad
	//Si un método realiza varias acciones y todas han de completarse con éxito debemos utilizar @Transactional
	//Si una de estas acciones falla se produce un "ROLLBACK" y las acciones anteriores ya ejecutadas se revierten.
	//Por defecto en Spring un rollback solo se produce cuando se produce un RuntimeException (unchecked)
	//No hace rollback en las excepciones IOException (checked). Esto se puede cambiar, es decir que el proceso
	//de rollback se produzca en ambos casos. Para conseguirlo debemos anotar 
	//@Transactional(rollbackFor = Exception.class)
	//Cuando no utilizar @Transactional:
	//1) en métodos que solo leen datos
	//2) en métodos que solo ejecuten una sola operación
	//3) en la mayoría de los métodos de Jpa hibernate que son transaccionales por defecto
	
	//RESUMEN: "si algo falla quiero que todo se deshaga"
	
	@Transactional(rollbackFor = Exception.class)
	public Tematica actualizarTematica(Long id) {
		
		Tematica tematica = tematicaRepository.findById(id).orElseThrow( () -> new EntityNotFoundException("La temática con id " + id + " no existe por lo tanto no podemos ponerla como temática activa"));
		
		//Ponemos todas desactualizadas
		tematicaRepository.desactualizarTodasMenosUna(id);
		
		//tematica.setActual(1);
		
		return tematica;
	}
	
	
	public Tematica findActual() {
		
		
		return tematicaRepository.findByActual(1).getFirst();
		
		
	}
	

}
