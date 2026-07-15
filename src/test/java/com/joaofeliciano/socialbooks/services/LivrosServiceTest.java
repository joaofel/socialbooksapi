package com.joaofeliciano.socialbooks.services;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.EmptyResultDataAccessException;

import com.joaofeliciano.socialbooks.domain.Comentario;
import com.joaofeliciano.socialbooks.domain.Livro;
import com.joaofeliciano.socialbooks.repository.ComentariosRepository;
import com.joaofeliciano.socialbooks.repository.LivrosRepository;
import com.joaofeliciano.socialbooks.services.exceptions.LivroNotFoundException;

@ExtendWith(MockitoExtension.class)
class LivrosServiceTest {

	@Mock
	private LivrosRepository livrosRepository;

	@Mock
	private ComentariosRepository comentariosRepository;

	@InjectMocks
	private LivrosService livrosService;

	@Test
	void deveSalvarLivroLimpandoId() {
		Livro livro = new Livro("Dom Casmurro");
		livro.setId(50L);
		when(livrosRepository.save(any(Livro.class))).thenAnswer(invocation -> invocation.getArgument(0));

		Livro salvo = livrosService.salvar(livro);

		assertThat(salvo.getId()).isNull();
	}

	@Test
	void deveBuscarLivroPorId() {
		Livro livro = new Livro("A Hora da Estrela");
		livro.setId(1L);
		when(livrosRepository.findById(1L)).thenReturn(Optional.of(livro));

		Livro encontrado = livrosService.buscar(1L);

		assertThat(encontrado.getNome()).isEqualTo("A Hora da Estrela");
	}

	@Test
	void deveLancarExcecaoQuandoLivroNaoEncontrado() {
		when(livrosRepository.findById(99L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> livrosService.buscar(99L))
				.isInstanceOf(LivroNotFoundException.class);
	}

	@Test
	void deveLancarExcecaoAoDeletarLivroInexistente() {
		doThrow(new EmptyResultDataAccessException(1)).when(livrosRepository).deleteById(99L);

		assertThatThrownBy(() -> livrosService.deletar(99L))
				.isInstanceOf(LivroNotFoundException.class);
	}

	@Test
	void deveSalvarComentarioAssociandoAoLivro() {
		Livro livro = new Livro("Vidas Secas");
		livro.setId(1L);
		Comentario comentario = new Comentario();
		comentario.setTexto("Excelente leitura");

		when(livrosRepository.findById(1L)).thenReturn(Optional.of(livro));
		when(comentariosRepository.save(any(Comentario.class)))
				.thenAnswer(invocation -> invocation.getArgument(0));

		Comentario salvo = livrosService.salvarComentario(1L, comentario);

		assertThat(salvo.getLivro()).isSameAs(livro);
		assertThat(salvo.getData()).isNotNull();
		verify(comentariosRepository).save(comentario);
	}
}
