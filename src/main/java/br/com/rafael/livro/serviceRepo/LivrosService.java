package br.com.rafael.livro.serviceRepo;
import br.com.rafael.livro.models.Genero;
import br.com.rafael.livro.models.clas.Livros;
import br.com.rafael.livro.repository.LivroRepository;
import br.com.rafael.livro.models.records.LivrosDTO;
import br.com.rafael.livro.serviceAPI.ConsumoApi;
import br.com.rafael.livro.serviceAPI.ConvertDados;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@Service
public class LivrosService {

    private final LivroRepository repository;

    public LivrosService(LivroRepository repository) {
        this.repository = repository;
    }

    public void buscaListaLivro(String nome){
        Scanner scanner = new Scanner(System.in);

        ConsumoApi consumo = new ConsumoApi();
        ConvertDados conversor = new ConvertDados();

        final String ENDERECO = "https://www.googleapis.com/books/v1/volumes?q=:";
        final String API_KEY = "&key=AIzaSyAlwLWRAnGOQmHxSBVDPkezG2nrbCO4e_I";

        var json = consumo.obterDados(ENDERECO + nome.replace(" ", "+") + API_KEY);
        List<LivrosDTO> listLivrosDTO = conversor.obterListaDados(json, LivrosDTO.class);
        for (int i = 0; i < listLivrosDTO.size(); i++) {
            System.out.println(i + 1);
            System.out.println(listLivrosDTO.get(i));
        }

        System.out.println("""
                se desejar salvar algum livro digite o numero do livro
                0- não salvar 
                """);
        int escolha = scanner.nextInt();

        if (escolha != 0){
            escolha--;
            Livros livro = new Livros(listLivrosDTO.get(escolha));
            buscarOuSalvar(livro);
            System.out.println("Livro salvo com sucesso");
            System.out.println(livro);
        }else {
            System.out.println("Nenhum livro salvo");
        }
    }

    public Livros buscarOuSalvar(Livros livroBusca) {
        return repository.findByTituloIgnoreCase(livroBusca.getTitulo())
                .orElseGet(() -> repository.save(livroBusca));
    }

    public List<Livros> listarLivroBanco () {
        List<Livros> livrosBanco = repository.findAll();
        return livrosBanco;
    }

    public void BuscarLivroNome (String nome) {
        Scanner scanner = new Scanner(System.in);
        Optional livro = repository.findByTituloContainingIgnoreCase(nome);

        if (livro.isPresent()){
            var livroPesquisa = livro.get();
            System.out.println("Livro encontado no banco!");
            System.out.println(livroPesquisa);
        } else {
            System.out.println("""
                    Livro não presente no banco de dados :(
                    
                    Gostaria de pesquisar o livro para inserir na sua lista no banco?
                    1- Sim
                    2- Não
                    """);
            int pesquisarOuNao = scanner.nextInt();
            if (pesquisarOuNao == 1){
                buscaListaLivro(nome);
            }
        }
    }

    public List<Livros> BuscarLivroPaginas (){
        List<Livros> maioresLivros = repository.findTop5ByOrderByPaginasDesc();
        return maioresLivros;
    }

    public List<Livros> FiltrarPorGenero(Genero genero) {
        List<Livros> livrosPorGenero = repository.findByGeneroIgnoreCase(genero);
        return livrosPorGenero;
    }

    public List<Livros> FiltrarPorMaxPag(int paginas){
        List<Livros> livrosFiltrados = repository.findByPaginasGreaterThanEqual(paginas);
        return livrosFiltrados;
    }

    public List<Livros> FiltrarLivrosPorEditora (String editora){
        List<Livros> livrosFiltradosEditora = repository.findByEditoraIgnoreCase(editora);
        return livrosFiltradosEditora;
    }

}