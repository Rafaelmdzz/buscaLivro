package br.com.rafael.livro.principal;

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

import java.util.List;
import java.util.Scanner;

public class Principal {
    private Scanner scanner = new Scanner(System.in);
    private ConsumoApi consumo = new ConsumoApi();
    private ConvertDados conversor = new ConvertDados();
    AutorService autorService = Servicos.getService(AutorService.class);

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
                    2- Ver livros guardados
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
                            json = consumo.obterDados(ENDERECO+ livroPesquisa.replace(" ", "+") + API_KEY);
                            List<LivrosDTO> respostaApi = conversor.obterListaDados(json, LivrosDTO.class);

                            for (int i = 0; i < respostaApi.size(); i++) {
                                LivrosDTO livro = respostaApi.get(i);
                                System.out.printf("""
                                        
                                        Resposta numero %d
                                        
                                        Nome: %s
                                        Editora: %s
                                        Autor: %s
                                        Numero de paginas: %d
                                        """, i + 1, livro.volumeInfo().titulo(), livro.volumeInfo().editora(), livro.volumeInfo().autores(), livro.volumeInfo().paginas());
                            }

                            System.out.printf("""
                                    Salvar algum livro?
                                    0- não salvar nenhum
                                    se quiser salvar algum digite o numero do livro
                                    """);
                            int salvar = scanner.nextInt();
                            if (salvar != 0){
                                salvar -= 1;
                                Livros livroSalvo = new Livros(respostaApi.get(salvar));
                                livroRepositorio.save(livroSalvo);
                                System.out.println("Livro salvo corretamente!");
                            }
                        } else if (escPesquisa == 2) {
                            System.out.print("digite o nome do autor: ");
                            String autorPesquisa = scanner.nextLine();
                            autorPesquisa = scanner.nextLine();
                            json = consumo.obterDados(ENDERECO + "q=inauthor:" + autorPesquisa.replace(" ", "+") + API_KEY);
                            AutorDTO autorDTO = conversor.obterDados(json, AutorDTO.class);
                            System.out.println("Autor:" + autorPesquisa);

                            for (int i = 0; i < autorDTO.livros().size(); i++) {
                                System.out.printf("""
                                    
                                    Resposta numero %d
                                        
                                        Nome: %s
                                        Editora: %s
                                        Autor: %s
                                        Numero de paginas: %d
                                    """, i + 1 , autorDTO.livros().get(i).volumeInfo().titulo(), autorDTO.livros().get(i).volumeInfo().editora(), autorDTO.livros().get(i).volumeInfo().autores(), autorDTO.livros().get(i).volumeInfo().paginas());

                            }

                            System.out.printf("""
                                    Salvar autor?
                                    0- não salvar nenhum
                                    1- Salvar
                                    """);

                            int salvar = scanner.nextInt();
                            System.out.println("Opção selecionada: " + salvar);

                            if (salvar != 0){
                                System.out.println("Entrou no IF");
//                                Autor autor = new Autor(autorPesquisa, autorDTO);

//                                System.out.println("Autor criado: " + autor);
//                                autorService.buscarOuSalvar(autor);;

                                System.out.println("Autor salvo corretamente!");
                                System.out.println("Livro salvo corretamente!");
                            }
                        }
                        break;
                    case 2:
                        List<Livros> livrosSalvos = livroRepositorio.findAll();
                        livrosSalvos.forEach(System.out::println);
                        break;
                    case 3:
                        break;
                }
            }
        }
    }

}
