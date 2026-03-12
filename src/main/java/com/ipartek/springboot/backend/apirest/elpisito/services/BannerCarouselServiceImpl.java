package com.ipartek.springboot.backend.apirest.elpisito.services;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ipartek.springboot.backend.apirest.elpisito.dtos.BannerCarouselImagenDTO;

import com.ipartek.springboot.backend.apirest.elpisito.dtos.ImagenDTO;
import com.ipartek.springboot.backend.apirest.elpisito.entities.BannerCarousel;
import com.ipartek.springboot.backend.apirest.elpisito.enumerators.EntidadImagen;
import com.ipartek.springboot.backend.apirest.elpisito.mappers.BannerCarouselMapper;

import com.ipartek.springboot.backend.apirest.elpisito.repositories.BannerCarouselRepository;


import jakarta.persistence.EntityNotFoundException;

@Service
public class BannerCarouselServiceImpl {
	
	
	@Autowired
	private BannerCarouselRepository bannerCarouselRepository;
	
	@Autowired
	private ImagenServiceImpl imagenService;
	
	@Autowired
	private BannerCarouselMapper bannerCarouselMapper;
	
	
	public List<BannerCarouselImagenDTO> findAllBulk(){
		
		List<BannerCarousel> bannersCarousel = bannerCarouselRepository.findAll(); 
		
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
	
	
	
	public List<BannerCarouselImagenDTO> findAllActiveBulk(){
		
		List<BannerCarousel> bannersCarousel = bannerCarouselRepository.findByActivo(1); 
		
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
	
	
	public BannerCarouselImagenDTO save(BannerCarousel bannerCarousel) {
		
		
		BannerCarousel bannerCarou= bannerCarouselRepository.save(bannerCarousel);	
		
		BannerCarouselImagenDTO elBannerCarousel =  bannerCarouselMapper.toDto(bannerCarou);//el BannerCarouselImagenDTO está sin imágenes
		  
		
		  List<ImagenDTO> imagenesBannerCarousel = imagenService.getImagenes(EntidadImagen.BANNER_CAROUSEL, elBannerCarousel.getId());
		  
		  elBannerCarousel.setImagenes(imagenesBannerCarousel);
		  
		  
		  return elBannerCarousel;
		
	}
	
	
	public BannerCarouselImagenDTO findById(Long id) {
		
		BannerCarousel bannerCarousel = bannerCarouselRepository.findById(id).orElseThrow( () -> new EntityNotFoundException("El banner carousel con id " + id + " no existe"));

		BannerCarouselImagenDTO elBannerCarousel =  bannerCarouselMapper.toDto(bannerCarousel);//el BannerCarouselImagenDTO está sin imágenes
		  
		
		  List<ImagenDTO> imagenesBannerCarousel = imagenService.getImagenes(EntidadImagen.BANNER_CAROUSEL, elBannerCarousel.getId());
		  
		  elBannerCarousel.setImagenes(imagenesBannerCarousel);
		  
		  
		  return elBannerCarousel;
		
		
		
	}
	
	
	public BannerCarousel deleteById(Long id) {
		
		//Una posible mejora sería borrar todas las imágenes del banner
		
		BannerCarousel bannerCarousel = bannerCarouselRepository.findById(id).orElseThrow( () -> new EntityNotFoundException("El banner carousel con id " + id + " que estás intentando eliminar no existe"));
		
		bannerCarouselRepository.deleteById(id);//DataAccessException (EmptyResultDataAccessException que hereda de DataAccessException)
		
		return bannerCarousel;
	}
	
	
	
	
	
	
	

}
