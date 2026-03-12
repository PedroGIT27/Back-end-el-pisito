package com.ipartek.springboot.backend.apirest.elpisito.services;

import java.util.List;

public interface GeneralService<T> {
	

	//Creamos unos métodos abstractos BASADOS en JpaRepository (por arquitectura)
	//Podemos elegir los que nos interesen (no hace falta crear todos)
	//También podemos añadir métodos personalizados (es decir que no estén en el JpaRepository
	
	List<T> findAll();
	List<T> findAllActive();
	T save(T t);
	T findById(Long id);
	T deleteById(Long id);

}
