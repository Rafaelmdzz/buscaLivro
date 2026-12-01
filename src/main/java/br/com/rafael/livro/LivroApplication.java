package br.com.rafael.livro;

import br.com.rafael.livro.principal.Principal;
import br.com.rafael.livro.repository.AutorRepository;
import br.com.rafael.livro.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LivroApplication implements CommandLineRunner {
	@Autowired
	private LivroRepository repositorioLivro;
	private AutorRepository repositorioAutor;

	public static void main(String[] args) {
		SpringApplication.run(LivroApplication.class, args);
	}


	@Override
	public void run(String... args) throws Exception {
		Principal principal = new Principal(repositorioLivro, repositorioAutor);
		principal.exibirmenu();
	}
}