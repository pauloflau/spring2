package com.jmp.api.servico;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jmp.api.modelo.Pessoa;
import com.jmp.api.repositorio.Repositorio;

@Service
public class Servico {
	
	@Autowired
	private Mensagem mensagem;
	
	@Autowired
	private Repositorio repositorio;
	
	public ResponseEntity<?> buscarPorCodigo(int codigo){
		if(repositorio.countByCodigo(codigo)==0) {
			mensagem.setMensagem("Nao foi encontrada nenhuma pessoa");
			return new ResponseEntity<>(mensagem, HttpStatus.BAD_REQUEST);
		}else {
			return new ResponseEntity<>(repositorio.findById(codigo), HttpStatus.OK);
		}
	}
	
	public ResponseEntity<?> listar(){
		return new ResponseEntity<>(repositorio.findAll(), HttpStatus.OK);
	}
	
	public ResponseEntity<?> cadastrar(Pessoa p){
		if(p.getNome().equals("")) {
			mensagem.setMensagem("O nome precisa ser preenchido");
			return new ResponseEntity<>(mensagem, HttpStatus.BAD_REQUEST);
		}else if(p.getIdade()<0) {
			mensagem.setMensagem("Informe uma idade valida");
			return new ResponseEntity<>(mensagem, HttpStatus.BAD_REQUEST);
		}else {
			return new ResponseEntity<>(repositorio.save(p), HttpStatus.CREATED);
		}
	}
}
