package br.com.rafael.livro.principal;

import br.com.rafael.livro.models.Genero;
import br.com.rafael.livro.models.clas.Autor;
import br.com.rafael.livro.models.clas.Livros;
import br.com.rafael.livro.models.records.AutorDTO;
import br.com.rafael.livro.models.records.LivrosDTO;
import br.com.rafael.livro.repository.AutorRepository;
import br.com.rafael.livro.repository.LivroRepository;
import br.com.rafael.livro.repository.Servicos;
import br.com.rafael.livro.serviceAPI.ConsumoApi;
import br.com.rafael.livro.serviceAPI.ConvertDados;
import br.com.rafael.livro.serviceRepo.AutorService;
import br.com.rafael.livro.serviceRepo.LivrosService;

import java.util.List;
import java.util.Scanner;

public class Principal {
    private Scanner scanner = new Scanner(System.in);
    private ConsumoApi consumo = new ConsumoApi();
    private ConvertDados conversor = new ConvertDados();
    AutorService autorService = Servicos.getService(AutorService.class);
    LivrosService livrosService = Servicos.getService(LivrosService.class);

    private final String ENDERECO = "https://www.googleapis.com/books/v1/volumes?q=";
    private final String API_KEY = "&key=AIzaSyAlwLWRAnGOQmHxSBVDPkezG2nrbCO4e_I";

    private LivroRepository livroRepositorio;
    private AutorRepository autorRepositorio;

    public Principal(LivroRepository repositorioLivro, AutorRepository repositorioAutor) {
        this.livroRepositorio = repositorioLivro;
        this.autorRepositorio = repositorioAutor;
    }

    public void exibirmenu(){
        var json = " ";

        System.out.println("bem vindo a busca livros");
        int escolha = -1;
        while ( escolha != 0){
            System.out.printf("""
                    Oque gostaria de fazer?
                    1- Fazer Pesquisa
                    2- Ver Livros / Autores guardados
                    3- Sair
                    """);
            escolha = scanner.nextInt();

            if (escolha >= 1 && escolha <= 3){
                switch (escolha){
                    case 1 :
                        System.out.printf("""
                                Gostaria de pesquisar:
                                1- Livro
                                2- Autor
                                """);
                        int escPesquisa = scanner.nextInt();

                        if (escPesquisa == 1){
                            System.out.print("digite o nome do livro: ");
                            String livroPesquisa = scanner.nextLine();
                            livroPesquisa = scanner.nextLine();

                            livrosService.buscaListaLivro(livroPesquisa);

//                            json = consumo.obterDados(ENDERECO+ livroPesquisa.replace(" ", "+") + API_KEY);
//                            List<LivrosDTO> respostaApi = conversor.obterListaDados(json, LivrosDTO.class);
//
//                            for (int i = 0; i < respostaApi.size(); i++) {
//                                LivrosDTO livro = respostaApi.get(i);
//                                System.out.printf("""
//
//                                        Resposta numero %d
//
//                                        Nome: %s
//                                        Editora: %s
//                                        Autor: %s
//                                        Numero de paginas: %d
//                                        """, i + 1, livro.volumeInfo().titulo(), livro.volumeInfo().editora(), livro.volumeInfo().autores(), livro.volumeInfo().paginas());
//                            }
//
//                            System.out.printf("""
//                                    Salvar algum livro?
//                                    0- não salvar nenhum
//                                    se quiser salvar algum digite o numero do livro
//                                    """);
//                            int salvar = scanner.nextInt();
//                            if (salvar != 0){
//                                salvar -= 1;
//                                Livros livroSalvo = new Livros(respostaApi.get(salvar));
//                                livroRepositorio.save(livroSalvo);
//                                System.out.println("Livro salvo corretamente!");
//                            }
                        } else if (escPesquisa == 2) {
                            System.out.print("digite o nome do autor: ");
                            String autorPesquisa = scanner.nextLine();
                            autorPesquisa = scanner.nextLine();

                            autorService.buscaAutor(autorPesquisa);

//                            json = consumo.obterDados(ENDERECO + "q=inauthor:" + autorPesquisa.replace(" ", "+") + API_KEY);
//                            AutorDTO autorDTO = conversor.obterDados(json, AutorDTO.class);
                            System.out.println("Autor:" + autorPesquisa);

                        }
                        break;
                    case 2:

                        System.out.println("""
                                1- Verificar livros
                                2- verificar Autores 
                                """);
                        int autorOuLivro = scanner.nextInt();
                        System.out.println("""
                                1- Pesquisar por nome
                                2- Listar todos
                                3- Ver maiores livros
                                4- Quantidade maxima de paginas
                                5- Filtrar por genero
                                6- Filtrar por editora
                                """);

                        int decisao = scanner.nextInt();

                        if (autorOuLivro == 1){
                            switch (decisao){
                                case 1:
                                    System.out.print("Qual o nome do livro: ");
                                    var nomeDoLivro = scanner.nextLine();
                                    nomeDoLivro = scanner.nextLine();
                                    livrosService.BuscarLivroNome(nomeDoLivro);
                                    break;
                                case 2:
                                    List<Livros> livrosBanco = livrosService.listarLivroBanco();
                                    livrosBanco.forEach(System.out::println);
                                    break;
                                case 3:
                                    List<Livros> livrosPagina = livrosService.BuscarLivroPaginas();
                                    livrosPagina.forEach(System.out::println);
                                    break;
                                case 4:
                                    System.out.print("Qual a quantidade maxima de paginas: ");
                                    int numeroMaxPag = scanner.nextInt();
                                    List<Livros> livrosFiltradosPagina = livrosService.FiltrarPorMaxPag(numeroMaxPag);
                                    livrosFiltradosPagina.forEach(System.out::println);
                                    break;
                                case 5:
                                    System.out.print("Digite a genero do livro: ");
                                    var genPesquisa = scanner.nextLine();
                                    genPesquisa = scanner.nextLine();
                                    Genero genero = Genero.fromPesquisa(genPesquisa);
                                    List<Livros> livrosGenero = livrosService.FiltrarPorGenero(genero);
                                    livrosGenero.forEach(System.out::println);
                                    break;
                                case 6:
                                    System.out.print("Qual a editora: ");
                                    String editora = scanner.nextLine();
                                    editora = scanner.nextLine();
                                    List<Livros> livrosFiltradosEditora = livrosService.FiltrarLivrosPorEditora(editora);
                                    livrosFiltradosEditora.forEach(System.out::println);
                            }


                        } else if (autorOuLivro == 2) {
                            if (decisao == 1){
                                System.out.print("Qual o nome do Autor: ");
                                var nomeDoAutor = scanner.nextLine();
                                nomeDoAutor = scanner.nextLine();
                                autorService.BuscarAutorNome(nomeDoAutor);
                            } else if (decisao == 2){
                                autorService.listarAutorBanco();
                            } else {
                                System.out.println("opção digitada não encontrada");
                            }
                        }


//                        List<Livros> livrosSalvos = livroRepositorio.findAll();
//                        livrosSalvos.forEach(System.out::println);
                        break;
                    case 3:
                        break;
                }
            }
        }
    }

}
