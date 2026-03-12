package com.ipartek.springboot.backend.apirest.elpisito.dtos;

import java.util.List;
import com.ipartek.springboot.backend.apirest.elpisito.entities.Operacion;
import com.ipartek.springboot.backend.apirest.elpisito.entities.Poblacion;
import com.ipartek.springboot.backend.apirest.elpisito.entities.Tipo;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class InmuebleImagenDTO {
	
	
	private Long id;
	private String via; //CALLE, PLAZA, CARRETERA, AVENIDA...
	private String claim; //Maravilloso piso!!!...
	private String nombreVia;
	private String numero;
	private String planta; //SIN PLANTA, PLANTA BAJA, PRIMERO, SEGUNDO...
	private String puerta; //A, B, C...
	private String apertura; //INTERIOR, EXTERIOR, SEMI-EXTERIOR
	private String orientacion; //NORTE, SUR...
	private Double superficieUtil;
	private Double superficieConstruida;
	private Double precio;	
	private Integer habitaciones;
	private Integer banhos;
	private String descripcion; //Una descripción ámplia del inmueble
	private String calefaccion; //"ELÉCTRICA, CENTRAL, GAS NATURAL...
	private Integer amueblado; //1 o 0
	private Integer balcones;
	private Integer garajes;
	private Integer piscina; //1 o 0
	private Integer trastero; //1 o 0
	private Integer ascensor; //1 o 0
	private Integer jardin; //1 o 0
	private Integer tendedero; //1 o 0
	private Integer portada; //1 o 0
	private Integer oportunidad; //1 o 0
	private Tipo tipo; 
	private Operacion operacion;
	private Poblacion poblacion; 
	private InmobiliariaImagenDTO inmobiliaria; 
	private Integer activo;
	private List<ImagenDTO> imagenes;
	
	


}
