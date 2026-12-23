package br.com.rafael.livro.models;

import java.util.List;

public enum Genero {
    FICCAO("Fiction", "Ficção"),
    ROMANCE("Romance", "Romance"),
    FANTASIA("Fantasy", "Fantasia"),
    FICCAO_CIENTIFICA("Science Fiction", "Ficção cientifica"),
    SUSPENSE("Suspense", "Suspense"),
    MISTERIO("Mystery", "Misterio"),
    TERROR("Horror", "Terror"),
    AVENTURA("Adventure", "Aventura"),
    DRAMA("Drama", "Drama"),
    HISTORIA("History", "Historia"),
    FILOSOFIA("Philosophy", "Philosophy"),
    PSICOLOGIA("Psychology", "Psicologia"),
    EDUCACAO("Education", "Educação"),
    INFANTIL("Juvenile Fiction", "Infantil");


    private String generoOmdb;
    private String generoPesquisa;

    Genero(String generoOmdb, String generoPesquisa) {
        this.generoOmdb = generoOmdb;
        this.generoPesquisa = generoPesquisa;
    }
    public static Genero fromGoogleBooks(List<String> generos) {
        return generos.stream()
                .map(String::trim)
                .map(Genero::fromImdb)
                .findFirst()
                .orElse(null);
    }

    public static Genero fromImdb(String text) {
        for (Genero categoria : Genero.values()) {
            if (categoria.generoOmdb.equalsIgnoreCase(text)) {
                return categoria;
            }
        }
        throw new IllegalArgumentException("Nenhuma categoria encontrada para a string fornecida: " + text);
    }
    public static Genero fromPesquisa(String text) {
        for (Genero categoria : Genero.values()) {
            if (categoria.generoPesquisa.equalsIgnoreCase(text)) {
                return categoria;
            }
        }
        throw new IllegalArgumentException("Nenhuma categoria encontrada para a string fornecida: " + text);
    }
}
