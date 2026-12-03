//package br.com.rafael.livro.serviceRepo;
//
//import br.com.rafael.livro.models.clas.Livros;
//import br.com.rafael.livro.repository.LivroRepository;
//import br.com.rafael.livro.models.records.LivrosDTO;
//import br.com.rafael.livro.serviceAPI.ConsumoApi;
//import br.com.rafael.livro.serviceAPI.ConvertDados;
//import org.springframework.stereotype.Service;
//
//@Service
//public class LivrosService {
//
//    private final LivroRepository repository;
//
//    public LivrosService(LivroRepository repository) {
//        this.repository = repository;
//    }
//
//    public Livros buscarOuSalvar(String nome) {
//        return repository.findByNomeIgnoreCase(nome)
//                .orElseGet(() -> repository.save(buscaAutor(nome)));
//    }
//
//    public static Livros buscaAutor(String nome){
//
//        ConsumoApi consumo = new ConsumoApi();
//        ConvertDados conversor = new ConvertDados();
//
//        final String ENDERECO = "https://www.googleapis.com/books/v1/volumes?q=inauthor:";
//        final String API_KEY = "&key=AIzaSyAlwLWRAnGOQmHxSBVDPkezG2nrbCO4e_I";
//
//        var json = consumo.obterDados(ENDERECO + nome.replace(" ", "+") + API_KEY);
//        LivrosDTO livrosDTO = conversor.obterDados(json, LivrosDTO.class);
//        Livros livros = new Livros(livrosDTO);
//        return livros;
//    }
//
//}