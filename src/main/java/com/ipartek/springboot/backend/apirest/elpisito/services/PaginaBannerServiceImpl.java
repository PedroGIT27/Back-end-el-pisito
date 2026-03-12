package com.ipartek.springboot.backend.apirest.elpisito.services;


import java.util.ArrayList;
import java.util.List;
import java.util.Map;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.ipartek.springboot.backend.apirest.elpisito.dtos.BannerIdDTO;
import com.ipartek.springboot.backend.apirest.elpisito.dtos.BannerImagenDTO;
import com.ipartek.springboot.backend.apirest.elpisito.dtos.ImagenDTO;
import com.ipartek.springboot.backend.apirest.elpisito.entities.Banner;

import com.ipartek.springboot.backend.apirest.elpisito.entities.Pagina;
import com.ipartek.springboot.backend.apirest.elpisito.enumerators.EntidadImagen;
import com.ipartek.springboot.backend.apirest.elpisito.mappers.BannerMapper;
import com.ipartek.springboot.backend.apirest.elpisito.repositories.BannerRepository;
import com.ipartek.springboot.backend.apirest.elpisito.repositories.PaginaRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class PaginaBannerServiceImpl {
	
	@Autowired
	private PaginaRepository paginaRepository;
	
	
	@Autowired
	private BannerRepository bannerRepository;
	
	
	@Autowired
	private BannerMapper bannerMapper;
	
	
	@Autowired
	private ImagenServiceImpl imagenService;
	
	
	
	public BannerImagenDTO addBannerToPagina(Long paginaId, Long bannerId) {
		
		
		 Pagina pagina = paginaRepository.findById(paginaId).orElseThrow( () -> new EntityNotFoundException("La página con id " + paginaId + " no existe, por lo tanto no podemos incluir un banner en ella"));
	     Banner banner = bannerRepository.findById(bannerId).orElseThrow( () -> new EntityNotFoundException("El banner con id " + bannerId + " no existe, por lo tanto no lo podemos incluir en ninguna página"));
	
	     
	     pagina.getBannersPagina().add(banner);//Aquí añadimos el banner
	     paginaRepository.save(pagina);//Es aquí donde hibernate establece la persistencia en la BBDD y se puede producir una excepcion (intentar crear una relación que ya existe)
	     
	     
		BannerImagenDTO elBanner =  bannerMapper.toDto(banner);//el BannerImagenDTO está sin imágenes
		  
		
		  List<ImagenDTO> imagenesBanner = imagenService.getImagenes(EntidadImagen.BANNER, elBanner.getId());
		  
		  elBanner.setImagenes(imagenesBanner);
		  
		  
		  return elBanner;
	   
	     
	     
	     
	     
	}
	
	
	public BannerImagenDTO deleteBannerToPagina(Long paginaId, Long bannerId){
		
		 Pagina pagina = paginaRepository.findById(paginaId).orElseThrow( () -> new EntityNotFoundException("La página con id " + paginaId + " no existe, por lo tanto no podemos eliminar un banner en ella"));
	     Banner banner = bannerRepository.findById(bannerId).orElseThrow( () -> new EntityNotFoundException("El banner con id " + bannerId + " no existe, por lo tanto no lo podemos eliminar de ninguna página"));
		
	     pagina.getBannersPagina().remove(banner);//Aquí eliminamos el banner
	     paginaRepository.save(pagina);//Es aquí donde hibernate establece la persistencia en la BBDD y se puede producir una excepcion (intentar crear una relación que ya existe)
		
	     
		BannerImagenDTO elBanner =  bannerMapper.toDto(banner);//el BannerImagenDTO está sin imágenes
		  
		
		  List<ImagenDTO> imagenesBanner = imagenService.getImagenes(EntidadImagen.BANNER, elBanner.getId());
		  
		  elBanner.setImagenes(imagenesBanner);
		  
		  
		  return elBanner;
		
	}
	
	
	//A partir de un id de Pagina devuelve todos los banners incluídos en esa Pagina
	public List<BannerImagenDTO> findBannersPagina(Long paginaId){
		
		Pagina pagina = paginaRepository.findById(paginaId).orElseThrow( () -> new EntityNotFoundException("La página con id " + paginaId + " no existe, por lo tanto no tiene ningún banner"));	
		List<Banner> banners =  new ArrayList<>( pagina.getBannersPagina() );//El constructor del array list admite un set                   
	
		
		List<BannerImagenDTO> dtos = bannerMapper.toDtoList(banners); //Un List de Banners sin imágenes
		
		
		List<Long> ids = dtos.stream()
		.map(BannerImagenDTO::getId)
		.toList();
		

		
		 Map<Long, List<ImagenDTO>> imagenesMap = imagenService.getImagenesPorEntidadBulk(EntidadImagen.BANNER, ids);

		 for( BannerImagenDTO dto : dtos) {
			 
			 dto.setImagenes(imagenesMap.getOrDefault(dto.getId(),List.of()));
			 
			 
		 }
		 
		 return dtos;
		
		
		

	}
	
	
	
	
	
	//A partir de un id de Pagina devuelve solo los ids de los banners incluídos en esa Pagina
	public List<BannerIdDTO> findBannersIdPagina(Long paginaId){
		
		Pagina pagina = paginaRepository.findById(paginaId).orElseThrow( () -> new EntityNotFoundException("La página con id " + paginaId + " no existe, por lo tanto no tiene ningún banner"));	
		

		List<Banner> banners = new ArrayList<>( pagina.getBannersPagina() );
		
		return bannerMapper.toDtoIdList(banners);
	
		
		
		
	
	}
	
	
	

}
