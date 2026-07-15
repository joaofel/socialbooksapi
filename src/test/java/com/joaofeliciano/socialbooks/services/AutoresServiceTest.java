package com.joaofeliciano.socialbooks.services;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.joaofeliciano.socialbooks.domain.Autor;
import com.joaofeliciano.socialbooks.repository.AutoresRepository;
import com.joaofeliciano.socialbooks.services.exceptions.AutorExistenteException;
import com.joaofeliciano.socialbooks.services.exceptions.AutorNotFoundException;

@ExtendWith(MockitoExtension.class)
class AutoresServiceTest {

	@Mock
	private AutoresRepository autoresRepository;

	@InjectMocks
	private AutoresService autoresService;

	@Test
	void deveListarAutores() {
		Autor autor = new Autor();
		autor.setNome("Machado de Assis");
		when(autoresRepository.findAll()).thenReturn(List.of(autor));

		List<Autor> autores = autoresService.listar();

		assertThat(autores).hasSize(1);
		assertThat(autores.get(0).getNome()).isEqualTo("Machado de Assis");
	}

	@Test
	void deveSalvarAutorNovo() {
		Autor autor = new Autor();
		autor.setNome("Clarice Lispector");
		when(autoresRepository.save(autor)).thenReturn(autor);

		Autor salvo = autoresService.salvar(autor);

		assertThat(salvo).isSameAs(autor);
		verify(autoresRepository).save(autor);
	}

	@Test
	void deveLancarExcecaoAoSalvarAutorExistente() {
		Autor autor = new Autor();
		autor.setId(1L);
		when(autoresRepository.findById(1L)).thenReturn(Optional.of(autor));

		assertThatThrownBy(() -> autoresService.salvar(autor))
				.isInstanceOf(AutorExistenteException.class);

		verify(autoresRepository, never()).save(any(Autor.class));
	}

	@Test
	void deveBuscarAutorPorId() {
		Autor autor = new Autor();
		autor.setId(1L);
		when(autoresRepository.findById(1L)).thenReturn(Optional.of(autor));

		Autor encontrado = autoresService.buscar(1L);

		assertThat(encontrado.getId()).isEqualTo(1L);
	}

	@Test
	void deveLancarExcecaoQuandoAutorNaoEncontrado() {
		when(autoresRepository.findById(99L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> autoresService.buscar(99L))
				.isInstanceOf(AutorNotFoundException.class);
	}
}
