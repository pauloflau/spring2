package com.jmp.api.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.jmp.api.modelo.Pessoa;


@Repository
public interface Repositorio extends JpaRepository<Pessoa, Integer>{
	List<Pessoa> findByIdade(int idade);
	List<Pessoa> findByOrderByNome();
	List<Pessoa> findByNomeOrderByIdade(String nome);
	List<Pessoa> findByNomeContaining(String nome);
	@Query(value="SELECT SUM(idade) FROM pessoas", nativeQuery=true)
	int somaIdade();	
	@Query(value="SELECT * FROM pessoas WHERE idade>=:idade", nativeQuery=true)
	List<Pessoa> idadeMaiorIgual(int idade);
	int countByCodigo(int codigo);
}
