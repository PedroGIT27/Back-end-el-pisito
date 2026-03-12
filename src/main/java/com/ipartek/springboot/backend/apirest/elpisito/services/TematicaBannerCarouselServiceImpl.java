package com.ipartek.springboot.backend.apirest.elpisito.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ipartek.springboot.backend.apirest.elpisito.dtos.BannerCarouselIdDTO;
import com.ipartek.springboot.backend.apirest.elpisito.dtos.BannerCarouselImagenDTO;

import com.ipartek.springboot.backend.apirest.elpisito.dtos.ImagenDTO;

import com.ipartek.springboot.backend.apirest.elpisito.entities.BannerCarousel;

import com.ipartek.springboot.backend.apirest.elpisito.entities.Tematica;
import com.ipartek.springboot.backend.apirest.elpisito.enumerators.EntidadImagen;
import com.ipartek.springboot.backend.apirest.elpisito.mappers.BannerCarouselMapper;

import com.ipartek.springboot.backend.apirest.elpisito.repositories.BannerCarouselRepository;

import com.ipartek.springboot.backend.apirest.elpisito.repositories.TematicaRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class TematicaBannerCarouselServiceImpl {
	
	@Autowired
	private TematicaRepository tematicaRepository;
	
	
	@Autowired
	private BannerCarouselRepository bannerCarouselRepository;
	
	
	@Autowired
	private BannerCarouselMapper bannerCarouselMapper;
	
	
	@Autowired
	private ImagenServiceImpl imagenService;
	
	
	
	public BannerCarouselImagenDTO addBannerCarouselToTematica(Long tematicaId, Long bannerCarouselId) {
		
		
		 Tematica tematica = tematicaRepository.findById(tematicaId).orElseThrow( () -> new EntityNotFoundException("La temática con id " + tematicaId + " no existe, por lo tanto no podemos incluir un banner carousel en ella"));
	     BannerCarousel bannerCarousel = bannerCarouselRepository.findById(bannerCarouselId).orElseThrow( () -> new EntityNotFoundException("El banner carousel con id " + bannerCarouselId + " no existe, por lo tanto no lo podemos incluir en ninguna temática"));
	
	     tematica.getBannersCarousel().add(bannerCarousel);//Aquí añadimos el banner
	     tematicaRepository.save(tematica);//Es aquí donde hibernate establece la persistencia en la BBDD y se puede producir una excepcion (intentar crear una relación que ya existe)
	     
		BannerCarouselImagenDTO elBannerCarousel =  bannerCarouselMapper.toDto(bannerCarousel);//el BannerCarouselImagenDTO está sin imágenes
		  
		
		  List<ImagenDTO> imagenesBannerCarousel = imagenService.getImagenes(EntidadImagen.BANNER_CAROUSEL, elBannerCarousel.getId());
		  
		  elBannerCarousel.setImagenes(imagenesBannerCarousel);
		  
		  
		  return elBannerCarousel;

	     
	     
	}
	
	
	public BannerCarouselImagenDTO deleteBannerCarouselToTematica(Long tematicaId, Long bannerCarouselId){
		
		 Tematica tematica = tematicaRepository.findById(tematicaId).orElseThrow( () -> new EntityNotFoundException("La temática con id " + tematicaId + " no existe, por lo tanto no podemos eliminar un banner carousel en ella"));
	     BannerCarousel bannerCarousel = bannerCarouselRepository.findById(bannerCarouselId).orElseThrow( () -> new EntityNotFoundException("El banner carousel con id " + bannerCarouselId + " no existe, por lo tanto no podemos eliminar un banner carousel en ella"));
	
	     tematica.getBannersCarousel().remove(bannerCarousel);//Aquí añadimos el banner
	     tematicaRepository.save(tematica);//Es aquí donde hibernate establece la persistencia en la BBDD y se puede producir una excepcion (intentar crear una relación que ya existe)
	     
	     
		BannerCarouselImagenDTO elBannerCarousel =  bannerCarouselMapper.toDto(bannerCarousel);//el BannerCarouselImagenDTO está sin imágenes
		  
		
		  List<ImagenDTO> imagenesBannerCarousel = imagenService.getImagenes(EntidadImagen.BANNER_CAROUSEL, elBannerCarousel.getId());
		  
		  elBannerCarousel.setImagenes(imagenesBannerCarousel);
		  
		  
		  return elBannerCarousel;
	}
	
	
	//A partir de un id de Tematica devuelve todos los banners carousel incluídos en esa Tematica
	public List<BannerCarouselImagenDTO> findBannersCarouselTematica(Long tematicaId){
		
		Tematica tematica = tematicaRepository.findById(tematicaId).orElseThrow( () -> new EntityNotFoundException("La temática con id " + tematicaId + " no existe, por lo tanto no tiene ningún banner carousel"));	
		List<BannerCarousel> bannersCarousel =  new ArrayList<>( tematica.getBannersCarousel());//El constructor del array list admite un set                   
	
		List<BannerCarouselImagenDTO> dtos = bannerCarouselMapper.toDtoList(bannersCarousel); //Un List de Banners Carousel sin imágenes
		
		
		List<Long> ids = dtos.stream()
		.map(BannerCarouselImagenDTO::getId)
		.toList();
		

		
		 Map<Long, List<ImagenDTO>> imagenesMap = imagenService.getImagenesPorEntidadBulk(EntidadImagen.BANNER_CAROUSEL, ids);

		 for( BannerCarouselImagenDTO dto : dtos) {
			 
			 dto.setImagenes(imagenesMap.getOrDefault(dto.getId(),List.of()));
			 
			 
		 }
		 
		 return dtos;
	}
	
	
	
	
	
	//A partir de un id de Tematica devuelve solo los ids de los banners carousel incluídos en esa Tematica
	public List<BannerCarouselIdDTO> findBannersCarouselIdTematica(Long tematicaId){
		
		Tematica tematica = tematicaRepository.findById(tematicaId).orElseThrow( () -> new EntityNotFoundException("La temática con id " + tematicaId + " no existe, por lo tanto no tiene ningún banner carousel"));	
		
	
		List<BannerCarousel> bannersCarousel = new ArrayList<>( tematica.getBannersCarousel() );
		
		return bannerCarouselMapper.toDtoIdList(bannersCarousel);
	
		
		
		
	
	}
	
	
	

}
