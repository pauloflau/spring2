package com.jmp.api.controle;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jmp.api.modelo.Pessoa;
import com.jmp.api.repositorio.Repositorio;
import com.jmp.api.servico.Servico;

@RestController
public class Controle {
	
	@Autowired
	Repositorio repositorio;
	
	@Autowired
	Servico servico;
	
	
	@GetMapping("/api/idadeMaior/{idade}")
	public List<Pessoa> idadeMaior(@PathVariable int idade) {
		return repositorio.idadeMaiorIgual(idade);
	}
	
	@GetMapping("/api/soma")
	public int soma() {
		return repositorio.somaIdade();
	}
	@GetMapping("/api/contemNome/{nome}")
	public List<Pessoa> contemNome(@PathVariable String nome){
		return repositorio.findByNomeContaining(nome);
	}
	
	@GetMapping("/api/ordenaIdade/{nome}")
	public List<Pessoa> ordenaIdade(@PathVariable String nome){
		return repositorio.findByNomeOrderByIdade(nome);
	}
	
	@GetMapping("/api/ordenado")
	public List<Pessoa> ordena(){
		return repositorio.findByOrderByNome();
	}
	
	@GetMapping("/api/count")
	public int contador() {
		return (int) repositorio.count();
	}
	
	@DeleteMapping("/api/{codigo}")
	public void remover(@PathVariable int codigo) {
		Pessoa p = repositorio.findById(codigo).get();
		repositorio.delete(p);
	}
	
	@PutMapping("/api")
	public Pessoa editar(@RequestBody Pessoa p) {
		return repositorio.save(p);
	}
	
	@GetMapping("/api/idades/{idade}")
	public List<Pessoa> findByIdade(@PathVariable int idade){
		return repositorio.findByIdade(idade);
	}
	
	@GetMapping("/api/{codigo}")
	public ResponseEntity<?> findById(@PathVariable Integer codigo) {
		return servico.buscarPorCodigo(codigo);
	}
	
	@GetMapping("/api")
	public ResponseEntity<?> listar(){
		return servico.listar();
	}
	
	@PostMapping("/api")
	public ResponseEntity<?> cadastrar(@RequestBody Pessoa p) {
		return servico.cadastrar(p);
	}
	
	@PostMapping("/pessoa")
	public Pessoa pessoa(@RequestBody Pessoa pessoa) {
		return pessoa;
	}
	
	@GetMapping("/boasvindas")
	public String bemVindo() {
		return "Bem vindo";
	}
	
	@GetMapping("/boasvindas/{nome}")
	public String bemVindo(@PathVariable String nome) {
		return "Bem vindo " + nome;	
	}
}
