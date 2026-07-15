package com.joaofeliciano.socialbooks.services;

import java.util.Date;
import java.util.List;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import com.joaofeliciano.socialbooks.domain.Comentario;
import com.joaofeliciano.socialbooks.domain.Livro;
import com.joaofeliciano.socialbooks.repository.ComentariosRepository;
import com.joaofeliciano.socialbooks.repository.LivrosRepository;
import com.joaofeliciano.socialbooks.services.exceptions.LivroNotFoundException;

@Service
public class LivrosService {

	private final LivrosRepository livrosRepository;

	private final ComentariosRepository comentariosRepository;

	public LivrosService(LivrosRepository livrosRepository, ComentariosRepository comentariosRepository) {
		this.livrosRepository = livrosRepository;
		this.comentariosRepository = comentariosRepository;
	}

	public List<Livro> listar() {
		return livrosRepository.findAll();
	}

	public Livro buscar(Long id) {
		return livrosRepository.findById(id)
				.orElseThrow(() -> new LivroNotFoundException("O livro não pode ser encontrado."));
	}

	public Livro salvar(Livro livro) {
		livro.setId(null);
		return livrosRepository.save(livro);
	}

	public void deletar(Long id) {

		try{
			livrosRepository.deleteById(id);
		}catch (EmptyResultDataAccessException e) {
			throw new LivroNotFoundException("O livro não pode ser encontrado.");
		}
	}

	public void atualizar(Livro livro) {
		verificarExistencia(livro);
		livrosRepository.save(livro);
	}

	private void verificarExistencia(Livro livro) {
		buscar(livro.getId());
	}

	public Comentario salvarComentario(Long livroId, Comentario comentario) {
		Livro livro = buscar(livroId);

		comentario.setLivro(livro);
		comentario.setData(new Date());

		return comentariosRepository.save(comentario);
	}

	public List<Comentario> listarComentarios(Long livroId) {
		Livro livro = buscar(livroId);
		return livro.getComentarios();
	}
}
