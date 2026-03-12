package com.ipartek.springboot.backend.apirest.elpisito.entities;

import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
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
@Entity
@Table(name="banners_carousel")
public class BannerCarousel {
	
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)//IDENTITY es un incremental para MySQL
	@Column
	private Long id;
	
	@Column
	private String titular;
	
	@Column
	private String claim;
	
	
	@Column
	private Integer activo;
	
	
	@ManyToMany(mappedBy = "bannersCarousel")
	private Set<Tematica> tematicas;//(en las que está el banner)
	
	
	@PrePersist
	public void prePersist() {
		
		if (activo == null) activo = 1;
		
	}
	
	
	

}
