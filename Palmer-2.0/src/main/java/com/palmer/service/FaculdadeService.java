package com.palmer.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.palmer.entidade.Faculdade;
import com.palmer.entidade.Login;
import com.palmer.repository.FaculdadeRepository;

@Service
public class FaculdadeService {
	private final FaculdadeRepository faculdadeRepository;

	@Autowired
	public FaculdadeService(FaculdadeRepository faculdadeRepository) {
		this.faculdadeRepository = faculdadeRepository;
	}

	public List<Faculdade> buscaTodoFaculdade() {
		return faculdadeRepository.findAll();
	}

	public Faculdade buscaFaculdadeById(Long id) {
		Optional<Faculdade> Faculdade = faculdadeRepository.findById(id);
		return Faculdade.orElse(null);
	}

	public Faculdade salvarFaculdade(Faculdade faculdade) {
		return faculdadeRepository.save(faculdade);
	}

	public Faculdade alterarFaculdade(Long id, Faculdade alterarU) {
		Optional<Faculdade> existeFaculdade = faculdadeRepository.findById(id);
		if (existeFaculdade.isPresent()) {
			alterarU.setId(id);
			return faculdadeRepository.save(alterarU);
		}
		return null;
	}

	public boolean ApagarFaculdade(Long id) {
		Optional<Faculdade> existeFaculdade = faculdadeRepository.findById(id);
		if (existeFaculdade.isPresent()) {
			faculdadeRepository.deleteById(id);
			return true;
		}
		return false;

	}
}

