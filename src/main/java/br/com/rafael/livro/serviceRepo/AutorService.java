package br.com.rafael.livro.serviceRepo;

import br.com.rafael.livro.models.clas.Autor;
import br.com.rafael.livro.repository.AutorRepository;
import br.com.rafael.livro.models.records.AutorDTO;
import br.com.rafael.livro.serviceAPI.ConsumoApi;
import br.com.rafael.livro.serviceAPI.ConvertDados;
import org.springframework.stereotype.Service;

@Service
public class AutorService {

    private final AutorRepository repository;

    public AutorService(AutorRepository repository) {
        this.repository = repository;
    }

    public Autor buscarOuSalvar(String nome) {
        return repository.findByNomeIgnoreCase(nome)
                .orElseGet(() -> repository.save(buscaAutor(nome)));
    }

    public static Autor buscaAutor(String nome){

        ConsumoApi consumo = new ConsumoApi();
        ConvertDados conversor = new ConvertDados();

        final String ENDERECO = "https://www.googleapis.com/books/v1/volumes?q=inauthor:";
        final String API_KEY = "&key=AIzaSyAlwLWRAnGOQmHxSBVDPkezG2nrbCO4e_I";

        var json = consumo.obterDados(ENDERECO + nome.replace(" ", "+") + API_KEY);
        AutorDTO autorDTO = conversor.obterDados(json, AutorDTO.class);
        Autor autor = new Autor(nome);
        return autor;
    }

}