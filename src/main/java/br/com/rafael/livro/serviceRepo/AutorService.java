package br.com.rafael.livro.serviceRepo;

import br.com.rafael.livro.models.clas.Autor;
import br.com.rafael.livro.models.clas.Livros;
import br.com.rafael.livro.repository.AutorRepository;
import br.com.rafael.livro.models.records.AutorDTO;
import br.com.rafael.livro.serviceAPI.ConsumoApi;
import br.com.rafael.livro.serviceAPI.ConvertDados;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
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
            buscarOuSalvar(nome);
            System.out.println("Autor salvo");
        }else {
            System.out.println("nenhum altor foi salvo");
        }



        Autor autor = new Autor(nome, autorDTO);
        return autor;
    }

    public Autor buscarOuSalvar(String nome) {
        return repository.findByNomeIgnoreCase(nome)
                .orElseGet(() -> repository.save(new Autor(nome)));
    }
    public void listarAutorBanco () {
        List<Autor> AutoresBanco = repository.findAll();
        AutoresBanco.forEach(System.out::println);
    }

    public void BuscarAutorNome (String nome) {
        Scanner scanner = new Scanner(System.in);
        Optional autor = repository.findByNomeContainingIgnoreCase(nome);

        if (autor.isPresent()){
            var autorPesquisa = autor.get();
            System.out.println("Autor encontado no banco!");
            System.out.println(autorPesquisa);
        } else {
            System.out.println("""
                    Autor não presente no banco de dados :(
                    
                    Gostaria de pesquisar o Autor para inserir na sua lista no banco?
                    1- Sim
                    2- Não
                    """);
            int pesquisarOuNao = scanner.nextInt();
            if (pesquisarOuNao == 1){
                buscaAutor(nome);
            }
        }
    }

}