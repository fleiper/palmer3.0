package com.palmer.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.palmer.entidade.Faculdade;
import com.palmer.service.FaculdadeService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag(name = " Modulo Login -", description= "API REST - GERENCIAMENTO DE Login")
@RestController
@RequestMapping("/faculdade")

public class FaculdadeController {
	
		private final FaculdadeService faculdadeService;

		@Autowired
		public FaculdadeController(FaculdadeService faculdadeService) {
			this.faculdadeService = faculdadeService;
		}
		
	    @Operation (summary = "localizar usuário por ID")
		@GetMapping("/{id}")
		public ResponseEntity<Faculdade> buscaFaculdadeControlId(@PathVariable Long id) {
	    	Faculdade Faculdade = faculdadeService.buscaFaculdadeById(id);
			if (Faculdade != null) {
				return ResponseEntity.ok(Faculdade);
			} else {
				return ResponseEntity.notFound().build();
			}
		}
	    
	    @Operation (summary = "localizar faculdade")
		@GetMapping("/")
		public ResponseEntity<List<Faculdade>> buscaTodosFaculdadeControl() {
			List<Faculdade> Faculdade = faculdadeService.buscaTodoFaculdade();
			return ResponseEntity.ok(Faculdade);
		}

	    @Operation (summary = "inserir faculdade")
		@PostMapping("/")
		public ResponseEntity<Faculdade> criarFaculdade(@RequestBody @Valid Faculdade faculdade) {
	    	Faculdade criarFaculdade= faculdadeService.salvarFaculdade(faculdade);
			return ResponseEntity.status(HttpStatus.CREATED).body(criarFaculdade);
		}
	    
	    @Operation (summary = "alterar dados da faculdade")
		@PutMapping("/{id}")
		public ResponseEntity<Faculdade> alterarFaculdade(@PathVariable Long id, @RequestBody Faculdade faculdade) {
	    	Faculdade alterarFaculdade = faculdadeService.alterarFaculdade(id, faculdade);
			if (alterarFaculdade != null) {
				return ResponseEntity.ok(alterarFaculdade);
			} else {
				return ResponseEntity.notFound().build();
			}
		}
	    
	    @Operation (summary = "deletar faculdade")
		@DeleteMapping("/{id}")
		public ResponseEntity<Faculdade> apagarFaculdade(@PathVariable Long id) {
			boolean Faculdade = faculdadeService.ApagarFaculdade(id);
			if (Faculdade) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
			} else {
				return ResponseEntity.notFound().build();
			}
		}
	}


