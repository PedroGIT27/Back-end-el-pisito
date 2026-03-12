package com.ipartek.springboot.backend.apirest.elpisito.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ipartek.springboot.backend.apirest.elpisito.dtos.BannerCarouselIdDTO;
import com.ipartek.springboot.backend.apirest.elpisito.dtos.BannerCarouselImagenDTO;

import com.ipartek.springboot.backend.apirest.elpisito.services.TematicaBannerCarouselServiceImpl;

@RestController
@RequestMapping("/api")
public class TematicaBannerCarouselRestController {
	
	
	@Autowired
	private TematicaBannerCarouselServiceImpl tematicaBannerCarouselService;
	
	
	@PostMapping("/tematica-bannercarousel")
	public ResponseEntity<BannerCarouselImagenDTO> addBannerCarouselToTematica(
			
			@RequestParam Long tematicaId, //El nombre utilizado "tematicaId" debe coincidir con el nombre utilizado en cliente
			@RequestParam Long bannerCarouselId //El nombre utilizado "bannerCarouselId" debe coincidir con el nombre utilizado en cliente
			
			){
		
		
		return ResponseEntity.ok(tematicaBannerCarouselService.addBannerCarouselToTematica(tematicaId, bannerCarouselId));//200
		
		
	}
	
	
	@DeleteMapping("/tematica-bannercarousel")
	public ResponseEntity<BannerCarouselImagenDTO> deleteBannerCarouselToTematica(
			
			@RequestParam Long tematicaId, //El nombre utilizado "tematicaId" debe coincidir con el nombre utilizado en cliente
			@RequestParam Long bannerCarouselId //El nombre utilizado "bannerCarouselId" debe coincidir con el nombre utilizado en cliente
			
			){
		
		
		return ResponseEntity.ok(tematicaBannerCarouselService.deleteBannerCarouselToTematica(tematicaId, bannerCarouselId));//200
		
		
	}
	
	
	
	@GetMapping("/bannerscarousel-tematica/{id}")
	ResponseEntity<List<BannerCarouselImagenDTO>> findBannersCarouselTematica(@PathVariable Long id){
		
		return ResponseEntity.ok(tematicaBannerCarouselService.findBannersCarouselTematica(id));//200
		
	}
	
	
	@GetMapping("/bannerscarouselid-tematica/{id}")
	ResponseEntity<List<BannerCarouselIdDTO>> findBannersCarouselIdTematica(@PathVariable Long id){
		
		return ResponseEntity.ok(tematicaBannerCarouselService.findBannersCarouselIdTematica(id));//200
		
	}
	
	
	
	
	
	
	

}
