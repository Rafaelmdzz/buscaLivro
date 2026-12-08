package br.com.rafael.livro.serviceRepo;

import br.com.rafael.livro.models.clas.Autor;
import br.com.rafael.livro.repository.AutorRepository;
import br.com.rafael.livro.models.records.AutorDTO;
import br.com.rafael.livro.serviceAPI.ConsumoApi;
import br.com.rafael.livro.serviceAPI.ConvertDados;
import org.springframework.stereotype.Service;

import java.util.Scanner;

@Service
public class AutorService {

    private final AutorRepository repository;

    public AutorService(AutorRepository repository) {
        this.repository = repository;
    }

    public Autor buscaAutor(String nome){
        Scanner scanner = new Scanner(System.in);

        ConsumoApi consumo = new ConsumoApi();
        ConvertDados conversor = new ConvertDados();

        final String ENDERECO = "https://www.googleapis.com/books/v1/volumes?q=inauthor:";
        final String API_KEY = "&key=AIzaSyAlwLWRAnGOQmHxSBVDPkezG2nrbCO4e_I";

        var json = consumo.obterDados(ENDERECO + nome.replace(" ", "+") + API_KEY);
        AutorDTO autorDTO = conversor.obterDados(json, AutorDTO.class);
        System.out.println(nome);
        System.out.println(autorDTO.livros());

        System.out.println("""
                gostaria de salvar o Autor no banco?
                1- Salvar
                2- não salvar 
                """);
        int escolha = scanner.nextInt();

        if (escolha == 1){
            Autor autor = new Autor(nome);
            repository.save(autor);
            System.out.println("Autor salvo");
        }else {
            System.out.println("nenhum altor foi salvo");
        }



        Autor autor = new Autor(nome, autorDTO);
        return autor;
    }

    public Autor buscarOuSalvar(String nome) {
        return repository.findByNomeIgnoreCase(nome)
                .orElseGet(() -> repository.save(buscaAutor(nome)));
    }

}