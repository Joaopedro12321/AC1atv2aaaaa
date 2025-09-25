package com.example.filmes;

import java.util.Arrays;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.filmes.models.Diretor;
import com.example.filmes.models.Filme;
import com.example.filmes.repository.DiretorRepository;
import com.example.filmes.repository.FilmeRepository;
@SpringBootApplication
public class FilmesApplication {
    public static void main(String[] args) {     SpringApplication.run(FilmesApplication.class, args);
    }
    @Bean
    CommandLineRunner init(FilmeRepository filmeRepository, DiretorRepository diretorRepository) {
        return args -> {
           
            Diretor d1 = new Diretor(null, "chaplin", null);
            Diretor d2 = new Diretor(null, "leonardo dicaprio", null);
            Filme f1 = new Filme(null, "de volta para o futuro", 222, d1);
            Filme f2 = new Filme(null, "minha mãe é uma peça", 111, d1);
            Filme f3 = new Filme(null, "Harry poter", 333, d2);
            d1.setFilmes(Arrays.asList(f1, f2));
            d2.setFilmes(Arrays.asList(f3));
            diretorRepository.saveAll(Arrays.asList(d1, d2));
            // Fr
            System.out.println("\n--- Filmes  duração > 222 ---");
            filmeRepository.findByDuracaoGreaterThan(222).forEach(System.out::println);
            System.out.println("\n--- Filmes com duração <= 111 ---");
            filmeRepository.findByDuracaoLessThanEqual(111).forEach(System.out::println);
            System.out.println("\n--- Filmes com duração <= 333 ---");
            filmeRepository.findByDuracaoLessThanEqual(333).forEach(System.out::println);
            System.out.println("\n--- Filmes cujo título começa com 'd' ---");
            filmeRepository.findByTituloStartingWith("d").forEach(System.out::println);
            // Dr
            System.out.println("\n--- Diretores nome começa com 'c' ---");
            diretorRepository.findByNomeStartingWith("C").forEach(System.out::println);
            System.out.println("\n--- Diretor com filme(chaplin)");
            Diretor diretorComFilmes = diretorRepository.findByIdWithFilmes(d2.getId());
            System.out.println("Diretor: " + diretorComFilmes.getNome());
            diretorComFilmes.getFilmes().forEach(f -> System.out.println(" - " + f.getTitulo()));
        };
    }
}