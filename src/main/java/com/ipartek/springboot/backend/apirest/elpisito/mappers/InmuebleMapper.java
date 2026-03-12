package com.ipartek.springboot.backend.apirest.elpisito.mappers;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.ipartek.springboot.backend.apirest.elpisito.dtos.InmuebleIdDTO;
import com.ipartek.springboot.backend.apirest.elpisito.dtos.InmuebleImagenDTO;
import com.ipartek.springboot.backend.apirest.elpisito.entities.Inmueble;


@Mapper(componentModel = "spring",uses = {InmobiliariaMapper.class})
public interface InmuebleMapper {
	
	
	List<InmuebleIdDTO> toDtoIdList(List<Inmueble> inmuebles);

	@Mapping(target = "imagenes", ignore=true)
	InmuebleImagenDTO toDto(Inmueble inmueble);
	
	List<InmuebleImagenDTO> toDtoList(List<Inmueble> inmuebles);


}


//MapStruct solo necesita @Mapping cuando tenemos que definir normas especiales de conversión
//campo a campo.
//En las listas, MapStruct reutiliza automáticamente el método que ya definimos para un solo objeto.
//¿Cuando utilizar @Mapping?: 
//1) Los nombres de los campos no coinciden
//2) Hay conversiones especiales
//3) Hay campos anidados
//En resumen @Mapping se usa para decir: "Este atributo del objeto origen va a este atributo de destino"

//En nuestro caso en concreto toDtoList no necesita @Mapping porque MapStruct ve que existe el método
//toDto...entonces internamente ya sabe qué hacer con el listado de objetos porque sabe qué hacer con
//un solo objeto (utiliza el método toDto para cada elemento de la lista)


//Primero mapstruct mapea los campos normales (en nuestro caso no tiene en cuenta "imagenes" --> (target = "imagenes", ignore=true)
//Después AUTOMÁTICAMENTE ejecuta @AfterMapping (no lo tenemos que llamar)
//1) Ejecuta lógica PERSONALIZADA después después del @Mapping
//2) Añade datos que no vienen en el objeto de origen (en nuestro caso Inmueble viene sin imágenes...)
//3) Usar un Servicio dentro del Mapper ( en nuestro caso  @Context ImagenServiceImpl imagenService)
//4) Mantener separado el mapeo normal del mapeo Bulk
//5) Evitar meter lógica de negocio dentro del mapping automático
//RESUMEN: ¿cuando lo empleamos?: cuando mapstruct temine su trabajo, yo completo lo que falta