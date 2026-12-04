package br.com.rafael.livro.models.records;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record LivrosDTO(
        @JsonAlias("id") String id,
        @JsonAlias("volumeInfo")VolumeInfoDTO volumeInfo
) {
    @Override
    public String toString() {
        return "LivrosDTO{" +
                "id='" + id + '\'' +
                ", titulo='" + volumeInfo.titulo() + '\'' +
                ", editora='" + volumeInfo.editora() + '\'' +
                ", autores=" + volumeInfo.autores() +
                ", lancamento='" + volumeInfo.lancamento() + '\'' +
                ", paginas=" + volumeInfo.paginas() +
                ", genero='" + volumeInfo.genero() + '\'' +
                ", capa=" + volumeInfo.capa() +
                '}';
    }
}
