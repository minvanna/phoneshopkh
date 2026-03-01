package com.vanna_java.school.phoneshop.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vanna_java.school.phoneshop.dto.BrandDTO;
import com.vanna_java.school.phoneshop.entity.Brand;
import com.vanna_java.school.phoneshop.service.BrandService;
import com.vanna_java.school.phoneshop.service.util.Mapper;

@RestController
@RequestMapping("brands")
@ResponseBody
public class BrandController {
	@Autowired
	private BrandService brandService;
	@PostMapping
	public ResponseEntity<?> create(@RequestBody BrandDTO brandDTO) {
		Brand brand = Mapper.toEntity(brandDTO);
		brandService.create(brand);
		
		return ResponseEntity.ok(brand);
	}
}
