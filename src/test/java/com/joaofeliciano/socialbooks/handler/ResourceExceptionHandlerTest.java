package com.joaofeliciano.socialbooks.handler;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class ResourceExceptionHandlerTest {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void deveRetornar404ComDetalhesDoErroQuandoLivroNaoExiste() throws Exception {
		mockMvc.perform(get("/livros/999").with(httpBasic("admin", "admin")))
				.andExpect(status().isNotFound())
				.andExpect(jsonPath("$.status").value(404))
				.andExpect(jsonPath("$.titulo").value("O livro não pode ser encontrado."))
				.andExpect(jsonPath("$.mensagemDesenvolvedor").value("O livro não pode ser encontrado."))
				.andExpect(jsonPath("$.timestamp").exists());
	}

	@Test
	void deveRetornar404ComDetalhesDoErroQuandoAutorNaoExiste() throws Exception {
		mockMvc.perform(get("/autores/999")
						.accept(MediaType.APPLICATION_JSON)
						.with(httpBasic("admin", "admin")))
				.andExpect(status().isNotFound())
				.andExpect(jsonPath("$.status").value(404))
				.andExpect(jsonPath("$.titulo").value("O autor não pode ser encontrado."))
				.andExpect(jsonPath("$.timestamp").exists());
	}
}
