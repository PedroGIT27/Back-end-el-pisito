package com.ipartek.springboot.backend.apirest.elpisito.repositories;



import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ipartek.springboot.backend.apirest.elpisito.entities.Imagen;
import com.ipartek.springboot.backend.apirest.elpisito.enumerators.EntidadImagen;

@Repository
public interface ImagenRepository extends JpaRepository<Imagen, Long> {
	
	
	//DERIVED QUERY METHODS
	//Devuelve todas las imágenes de una entidad
	List<Imagen> findByEntidadImagenAndEntidadId(EntidadImagen entidadImagen, Long entidadId);
		
	
	List<Imagen> findByEntidadImagenAndEntidadIdIn(EntidadImagen entidadImagen, List<Long> entidadIds);
	//¿Qué quiere decir In? --> busca todos los registros cuya entidadId esté dentro de una lista de valores
	//El parámetro, por supuesto, tiene que ser una colección

}
