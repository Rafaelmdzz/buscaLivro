package br.com.rafael.livro.repository;

import br.com.rafael.livro.models.clas.Livros;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LivroRepository extends JpaRepository<Livros, Long> {
    Optional<Livros> findByTituloContainingIgnoreCase(String titulo);
    Optional<Livros> findByTituloIgnoreCase(String titulo);
}
