package br.com.rafael.livro.serviceRepo;

import br.com.rafael.livro.models.clas.Autor;
import br.com.rafael.livro.repository.AutorRepository;
import br.com.rafael.livro.models.records.AutorDTO;
import br.com.rafael.livro.serviceAPI.ConsumoApi;
import br.com.rafael.livro.serviceAPI.ConvertDados;

public class AutorService {

    private static final ConsumoApi consumo = new ConsumoApi();
    private static final ConvertDados conversor = new ConvertDados();

    private static final String ENDERECO = "https://www.googleapis.com/books/v1/volumes?q=inauthor:";
    private static final String API_KEY = "&key=SUA_API_KEY";

    public static Autor buscarOuSalvar(String nome, AutorRepository repository) {
        return repository.findByNomeIgnoreCase(nome)
                .orElseGet(() -> repository.save(buscaAutor(nome)));
    }

    public static Autor buscaAutor(String nome) {
        var json = consumo.obterDados(ENDERECO + nome.replace(" ", "+") + API_KEY);
        AutorDTO autorDTO = conversor.obterDados(json, AutorDTO.class);
        return new Autor(nome, autorDTO);
    }
}