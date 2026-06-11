package UNIPAM.edu.trabalhoPratica.controller;

import UNIPAM.edu.trabalhoPratica.model.Categoria;
import UNIPAM.edu.trabalhoPratica.model.Livro;
import UNIPAM.edu.trabalhoPratica.repository.CategoriaRepository;
import UNIPAM.edu.trabalhoPratica.repository.LivroRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livros")
public class LivroController {

    private final LivroRepository livroRepository;
    private final CategoriaRepository categoriaRepository;

    public LivroController(LivroRepository livroRepository, CategoriaRepository categoriaRepository) {
        this.livroRepository = livroRepository;
        this.categoriaRepository = categoriaRepository;
    }

    // Salvar um novo Livro
    @PostMapping
    public ResponseEntity<?> salvar(@RequestBody Livro livro) {
        if (livro.getCategoria() == null || livro.getCategoria().getId() == null) {
            return ResponseEntity.badRequest().body("Informe uma categoria válida.");
        }

        Categoria categoria = categoriaRepository.findById(livro.getCategoria().getId())
                .orElse(null);

        if (categoria == null) {
            return ResponseEntity.badRequest().body("Categoria não encontrada.");
        }

        livro.setCategoria(categoria);
        Livro salvo = livroRepository.save(livro);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    // Listar todos os livros
    @GetMapping
    public ResponseEntity<List<Livro>> listarTodos() {
        return ResponseEntity.ok(livroRepository.findAll());
    }

    // Busca por título exato
    @GetMapping("/busca/titulo")
    public ResponseEntity<List<Livro>> buscarPorTitulo(@RequestParam String titulo) {
        return ResponseEntity.ok(livroRepository.findByTitulo(titulo));
    }

    // Busca por parte do título (ignorando maiúsculas/minúsculas)
    @GetMapping("/busca/titulo-parcial")
    public ResponseEntity<List<Livro>> buscarPorTituloParcial(@RequestParam String titulo) {
        return ResponseEntity.ok(livroRepository.findByTituloContainingIgnoreCase(titulo));
    }

    // Busca por categoria
    @GetMapping("/busca/categoria/{categoriaId}")
    public ResponseEntity<?> buscarPorCategoria(@PathVariable Long categoriaId) {
        Categoria categoria = categoriaRepository.findById(categoriaId)
                .orElse(null);

        if (categoria == null) {
            return ResponseEntity.badRequest().body("Categoria não encontrada.");
        }

        return ResponseEntity.ok(livroRepository.findByCategoria(categoria));
    }
}
