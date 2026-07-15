package com.joaofeliciano.socialbooks.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.joaofeliciano.socialbooks.domain.Autor;
import com.joaofeliciano.socialbooks.repository.AutoresRepository;
import com.joaofeliciano.socialbooks.services.exceptions.AutorExistenteException;
import com.joaofeliciano.socialbooks.services.exceptions.AutorNotFoundException;

@Service
public class AutoresService {

	@Autowired
	private AutoresRepository autoresRepository;
	
	public List<Autor> listar() {
		 return autoresRepository.findAll();			 
	}
	
	public Autor salvar(Autor autor) {
		
		if(autor.getId() != null) {
			Autor a = autoresRepository.findById(autor.getId()).orElse(null);

			if(a != null) {
				throw new AutorExistenteException("O autor já existe.");
			}
		}

		return autoresRepository.save(autor);
	}

	public Autor buscar(Long id) {
		return autoresRepository.findById(id)
				.orElseThrow(() -> new AutorNotFoundException("O autor não pode ser encontrado."));
	}
}
