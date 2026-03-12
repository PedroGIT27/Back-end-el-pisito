package com.ipartek.springboot.backend.apirest.elpisito.mappers;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


import com.ipartek.springboot.backend.apirest.elpisito.dtos.ImagenDTO;
import com.ipartek.springboot.backend.apirest.elpisito.entities.Imagen;

@Mapper(componentModel = "spring")
public interface ImagenMapper {
	
	@Mapping(
			target = "url",
			expression = "java(construirUrl(imagen))")
	ImagenDTO toDto(Imagen imagen);
	
	//Importante: en el caso de las listas (en este caso) no se necesita hacer nada dado que el
	//Mapper hace el mapeo automáticamente (toma el dato del mapeo individual: los elementos se
	//van mapeando uno a uno tal y como hemos especificado en "expression" )
	List<ImagenDTO> toDtoList(List<Imagen> imagenes);//Mapea listas (muy útil para BULK como, por ejemplo, en InmuebleService
	
	
	//En una interface de mapstruct podemos implementar métodos utilizando "default" (desde Java 8)
	default String construirUrl(Imagen img) {
		
		return "/api/imagenes/" + img.getEntidadImagen().name().toLowerCase() + "/" + img.getEntidadId() + "/" + img.getNombre();
		
	}

}

/*En el ecosistema de Spring, especialmente en Spring Data JPA, el término "Bulk" (a granel o en masa)
 *se refiere a la capacidad de procesar, leer, escribir o actualizar grandes volúmenes de datos en una sola
 *operación o en bloques (chunks) eficientes, en lugar de procesar registro por registro.
 *El objetivo principal es optimizar el rendimiento, reducir el tráfico de red con la BBDD y manejar eficientemente
 *la memoria al mover o transformar información.
 *En nuestro caso va a evitar tener que hacer cientos de llamadas a la API para obtener las imágenes de un listado
 *de inmuebles, por ejemplo*/
