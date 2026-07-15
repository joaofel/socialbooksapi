package com.joaofeliciano.socialbooks.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.joaofeliciano.socialbooks.domain.Autor;
import com.joaofeliciano.socialbooks.repository.AutoresRepository;
import com.joaofeliciano.socialbooks.services.exceptions.AutorExistenteException;
import com.joaofeliciano.socialbooks.services.exceptions.AutorNotFoundException;

@Service
public class AutoresService {

	private final AutoresRepository autoresRepository;

	public AutoresService(AutoresRepository autoresRepository) {
		this.autoresRepository = autoresRepository;
	}

	public List<Autor> listar() {
		return autoresRepository.findAll();
	}

	public Autor salvar(Autor autor) {

		if(autor.getId() != null && autoresRepository.existsById(autor.getId())) {
			throw new AutorExistenteException("O autor já existe.");
		}

		return autoresRepository.save(autor);
	}

	public Autor buscar(Long id) {
		return autoresRepository.findById(id)
				.orElseThrow(() -> new AutorNotFoundException("O autor não pode ser encontrado."));
	}
}
