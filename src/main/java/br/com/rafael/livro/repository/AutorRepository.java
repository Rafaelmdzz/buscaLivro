package br.com.rafael.livro.repository;

import br.com.rafael.livro.models.clas.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AutorRepository extends JpaRepository<Autor, Long> {
    Optional<Autor> findByNomeContainingIgnoreCase(String nome);
    Optional<Autor> findByNomeIgnoreCase(String nome);
}
