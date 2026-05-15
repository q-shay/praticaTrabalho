package com.biblioteca.repository;

import com.biblioteca.model.Categoria;
import com.biblioteca.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Long> {

    Optional<Livro> findByTitulo(String titulo);

    List<Livro> findByTituloContainingIgnoreCase(String trecho);

    List<Livro> findByCategoria(Categoria categoria);

    List<Livro> findByCategoriaId(Long categoriaId);

    boolean existsByIsbn(String isbn);
}
