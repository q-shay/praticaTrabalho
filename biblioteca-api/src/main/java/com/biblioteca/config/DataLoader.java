package com.biblioteca.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.biblioteca.model.Categoria;
import com.biblioteca.model.Livro;
import com.biblioteca.repository.CategoriaRepository;
import com.biblioteca.repository.LivroRepository;

@Configuration
public class DataLoader {

    @Bean
    public CommandLineRunner carregarDadosIniciais(
            CategoriaRepository categoriaRepository,
            LivroRepository livroRepository) {

        return args -> {
            Categoria romance   = categoriaRepository.save(new Categoria("Romance"));
            Categoria ficcao    = categoriaRepository.save(new Categoria("Ficção Científica"));
            Categoria historia  = categoriaRepository.save(new Categoria("História"));
            Categoria tecnico   = categoriaRepository.save(new Categoria("Técnico / Programação"));
            Categoria fantasia  = categoriaRepository.save(new Categoria("Fantasia"));
            Categoria manga     = categoriaRepository.save(new Categoria("Mangá"));

            livroRepository.save(new Livro("Dom Casmurro",                     "978-85-00-00001-1", romance));
            livroRepository.save(new Livro("Senhora",                          "978-85-00-00002-8", romance));
            livroRepository.save(new Livro("O Cortiço",                        "978-85-00-00003-5", romance));
            livroRepository.save(new Livro("Fundação",                         "978-85-00-00004-2", ficcao));
            livroRepository.save(new Livro("Duna",                             "978-85-00-00005-9", ficcao));
            livroRepository.save(new Livro("O Guia do Mochileiro das Galáxias","978-85-00-00006-6", ficcao));
            livroRepository.save(new Livro("The Electrical State",             "978-14-74-52297-4", ficcao));
            livroRepository.save(new Livro("O Problema dos Três Corpos",       "978-85-94-54100-1", ficcao));
            livroRepository.save(new Livro("Sapiens",                          "978-85-00-00007-3", historia));
            livroRepository.save(new Livro("1808",                             "978-85-00-00008-0", historia));
            livroRepository.save(new Livro("Clean Code",                       "978-85-00-00009-7", tecnico));
            livroRepository.save(new Livro("Spring Boot in Action",            "978-85-00-00010-3", tecnico));
            livroRepository.save(new Livro("Java: Como Programar",             "978-85-00-00011-0", tecnico));
            livroRepository.save(new Livro("O Senhor dos Anéis",               "978-85-00-00012-7", fantasia));
            livroRepository.save(new Livro("Harry Potter e a Pedra Filosofal", "978-85-00-00013-4", fantasia));
            livroRepository.save(new Livro("Ruri Dragon",                      "978-40-88-92826-2", manga));
            livroRepository.save(new Livro("Uma Musume: Cinderela Gray",       "978-40-88-92827-9", manga));
        };
    }
}
