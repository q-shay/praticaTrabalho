package UNIPAM.edu.trabalhoPratica.repository;

import UNIPAM.edu.trabalhoPratica.model.Categoria;
import UNIPAM.edu.trabalhoPratica.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LivroRepository extends JpaRepository<Livro, Long> {

    // Busca por título exato
    List<Livro> findByTitulo(String titulo);

    // Busca por parte do título (ignorando maiúsculas/minúsculas)
    List<Livro> findByTituloContainingIgnoreCase(String titulo);

    // Busca de livros por uma categoria específica
    List<Livro> findByCategoria(Categoria categoria);
}
