package com.joaofeliciano.socialbooks.handler;

import java.time.Instant;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.joaofeliciano.socialbooks.domain.DetalhesErro;
import com.joaofeliciano.socialbooks.services.exceptions.AutorExistenteException;
import com.joaofeliciano.socialbooks.services.exceptions.AutorNotFoundException;
import com.joaofeliciano.socialbooks.services.exceptions.LivroNotFoundException;

@ControllerAdvice
public class ResourceExceptionHandler {

	@ExceptionHandler(LivroNotFoundException.class)
	public ResponseEntity<DetalhesErro> handleLivroNotFound(LivroNotFoundException e) {
		return build(HttpStatus.NOT_FOUND, "O livro não pode ser encontrado.", e);
	}

	@ExceptionHandler(AutorExistenteException.class)
	public ResponseEntity<DetalhesErro> handleAutorExistente(AutorExistenteException e) {
		return build(HttpStatus.CONFLICT, "Autor já existente.", e);
	}

	@ExceptionHandler(AutorNotFoundException.class)
	public ResponseEntity<DetalhesErro> handleAutorNotFound(AutorNotFoundException e) {
		return build(HttpStatus.NOT_FOUND, "O autor não pode ser encontrado.", e);
	}

	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<DetalhesErro> handleDataIntegrityViolation(DataIntegrityViolationException e) {
		return build(HttpStatus.BAD_REQUEST, "Requisição inválida.", e);
	}

	private ResponseEntity<DetalhesErro> build(HttpStatus status, String titulo, Exception e) {
		DetalhesErro erro = new DetalhesErro();
		erro.setStatus(status.value());
		erro.setTimestamp(Instant.now());
		erro.setTitulo(titulo);
		erro.setMensagemDesenvolvedor(e.getMessage());

		return ResponseEntity.status(status).body(erro);
	}
}
