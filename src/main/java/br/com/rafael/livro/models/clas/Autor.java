package br.com.rafael.livro.models.clas;

import br.com.rafael.livro.models.records.AutorDTO;
import br.com.rafael.livro.models.records.LivrosDTO;
import br.com.rafael.livro.repository.AutorRepository;
import jakarta.persistence.*;

import java.util.List;
@Entity
public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;

    public Long getId() {
        return id;
    }

    public Autor() {
    }

    public Autor(String nome) {
        this.nome = nome;
    }

    public Autor(String nome, AutorDTO autor) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "Autor{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                '}';
    }
}
//        this.livrosAutor = autor.livros()
//                .stream()
//                .map(Livros::new)
//                .toList();