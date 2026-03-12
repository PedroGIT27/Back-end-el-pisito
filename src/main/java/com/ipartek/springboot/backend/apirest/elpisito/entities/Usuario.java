package com.ipartek.springboot.backend.apirest.elpisito.entities;



import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ipartek.springboot.backend.apirest.elpisito.enumerators.Rol;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;

import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
//import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
@Table(name="usuarios")
public class Usuario {
	
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)//IDENTITY es un incremental para MySQL
	@Column
	private Long id;
	
	@Column(unique=true)
	private String nombre;
	
	@Column
	private String password;
	
	@Column(name="password_open")
	private String passwordOpen;
	
	@Column(unique=true)
	private String email;
	
	@Enumerated(EnumType.STRING)
	@Column
	private Rol rol;
	
	
	@Column
	private Integer activo;
	
	
	//Elegimos Usuario como entidad dominante de la relación con Inmueble: es el Usuario el que 
	//"toma la decisión" de favoritar un inmueble y no al revés.
	@JsonIgnore
	@ManyToMany
	@JoinTable(
			
			name="usuario-inmueble",
			joinColumns = {@JoinColumn(name="usuario_id")},
			inverseJoinColumns = {@JoinColumn(name="inmueble_id")}		
			
			)
	private Set<Inmueble> inmueblesFavoritos; //Este es el mappedBy de Inmueble
	
	
	//Esta función es llamada automáticamente cuando se crea un nuevo objeto.
	//Jackson (encargado de serializar) setea como null los campos en los que
	//no pasamos datos al constructor por tener estos campos un valor inicial fijo:
	//en nuestro caso rol y activo (el id lo pone la BBDD)
	//Posteriormente, estos valores null son corregidos en @PrePersist
	//contructor --> Jackson --> @PrePersist
	//ESTA ANOTACIÓN COLOCARLA SIEMPRE AL FINAL 
	@PrePersist
	public void prePersist() {
		
		if (activo == null) activo = 1;
		if (rol == null) rol = Rol.ROLE_USUARIO;
	}

}
