package com.joaofeliciano.socialbooks.config;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class WebSecurityConfigTest {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void deveNegarAcessoSemAutenticacao() throws Exception {
		mockMvc.perform(get("/autores"))
				.andExpect(status().isUnauthorized());
	}

	@Test
	void deveNegarAcessoComCredenciaisInvalidas() throws Exception {
		mockMvc.perform(get("/autores").with(httpBasic("admin", "senha-errada")))
				.andExpect(status().isUnauthorized());
	}

	@Test
	void devePermitirAcessoComCredenciaisValidas() throws Exception {
		mockMvc.perform(get("/autores").with(httpBasic("admin", "admin")))
				.andExpect(status().isOk());
	}
}
