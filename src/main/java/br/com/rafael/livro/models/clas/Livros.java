package br.com.rafael.livro.models.clas;

import br.com.rafael.livro.models.Genero;
import br.com.rafael.livro.models.records.AutorDTO;
import br.com.rafael.livro.models.records.LivrosDTO;
import br.com.rafael.livro.repository.AutorRepository;
import br.com.rafael.livro.repository.Servicos;
import br.com.rafael.livro.serviceAPI.ConsumoApi;
import br.com.rafael.livro.serviceAPI.ConvertDados;
import br.com.rafael.livro.serviceRepo.AutorService;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "livros")
public class Livros {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_banco;

    private String id_api;
    private String titulo;
    private String editora;
    @ManyToMany (fetch = FetchType.EAGER)
    @JoinTable(
            name = "livros_autores",
            joinColumns = @JoinColumn(name = "livro_id"),
            inverseJoinColumns = @JoinColumn(name = "autor_id"))
    private List<Autor> autores;
    private String lancamento;
    @Column(columnDefinition = "TEXT")
    private String descricao;
    private Integer paginas;
    @ElementCollection(fetch = FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    private List<Genero> genero;
    private String capa;

    public Long getId_banco() {return id_banco;}

    public String getId_api() {return id_api;}

    public String getTitulo() {
        return titulo;
    }

    public String getEditora() {
        return editora;
    }

    public List<Autor> getAutores() {
        return autores;
    }

    public String getLancamento() {
        return lancamento;
    }

    public String getDescricao() {
        return descricao;
    }

    public Integer getPaginas() {
        return paginas;
    }

    public List<Genero> getGenero() {
        return genero;
    }

    public String getCapa() {
        return capa;
    }

    public Livros(LivrosDTO livrosDTO) {
        this.id_api = livrosDTO.id();
        this.titulo = livrosDTO.volumeInfo().titulo();
        this.autores = buscarListaAutor(livrosDTO.volumeInfo().autores());
        this.editora = livrosDTO.volumeInfo().editora();
        this.lancamento = livrosDTO.volumeInfo().lancamento();
        this.descricao = livrosDTO.volumeInfo().descricao();
        this.paginas = livrosDTO.volumeInfo().paginas();
        this.genero = Genero.fromGoogleBooks(livrosDTO.volumeInfo().genero());
        this.capa = livrosDTO.volumeInfo().capa().urlCapa();
    }

    public Livros() {
    }
    @Transient
    private ConsumoApi consumo = new ConsumoApi();
    @Transient
    private ConvertDados conversor = new ConvertDados();
    private List<Autor> buscarListaAutor(List<String> autores){
        List<Autor> autors = new ArrayList<>();
        AutorService autorService = Servicos.getService(AutorService.class);
        for (int i = 0; i < autores.size(); i++) {
            Autor autor = autorService.buscarOuSalvar(autores.get(i));
            autors.add(autor);
        }
        return autors;
    }

    @Override
    public String toString() {
        return "Livros{" +
                "id='" + id_api + '\'' +
                ", titulo='" + titulo + '\'' +
                ", editora='" + editora + '\'' +
                ", autores=" + autores +
                ", lancamento='" + lancamento + '\'' +
                ", paginas=" + paginas +
                ", genero='" + genero + '\'' +
                ", capa=" + capa +
                '}';
    }
}
