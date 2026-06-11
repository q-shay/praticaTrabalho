package UNIPAM.edu.trabalhoPratica.repository;

import UNIPAM.edu.trabalhoPratica.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
