package com.example.filmes.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.filmes.models.Filme;

public interface FilmeRepository extends JpaRepository<Filme, Long> {

    List<Filme> findByDuracaoGreaterThan(Integer duracao);

    List<Filme> findByDuracaoLessThanEqual(Integer duracao);

    List<Filme> findByTituloStartingWith(String titulo);
}