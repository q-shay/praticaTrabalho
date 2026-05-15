package com.biblioteca.controller;

import com.biblioteca.dto.LivroDTO;
import com.biblioteca.model.Livro;
import com.biblioteca.service.LivroService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/livros")
public class LivroController {

    private final LivroService livroService;

    @Autowired
    public LivroController(LivroService livroService) {
        this.livroService = livroService;
    }

    @PostMapping
    public ResponseEntity<?> salvar(@Valid @RequestBody LivroDTO dto) {
        try {
            Livro livro = livroService.salvar(dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(livro);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorResponse(e.getMessage()));
        }
    }

    @GetMapping
    public ResponseEntity<?> listar(
            @RequestParam(required = false) String titulo,
            @RequestParam(required = false) String tituloContem,
            @RequestParam(required = false) Long categoriaId) {

        if (titulo != null && !titulo.isBlank()) {
            return livroService.buscarPorTituloExato(titulo)
                .map(livro -> ResponseEntity.ok().body((Object) livro))
                .orElse(ResponseEntity.notFound().build());
        }
        if (tituloContem != null && !tituloContem.isBlank()) {
            return ResponseEntity.ok(livroService.buscarPorTrechoDeTitulo(tituloContem));
        }
        if (categoriaId != null) {
            return ResponseEntity.ok(livroService.buscarPorCategoria(categoriaId));
        }
        return ResponseEntity.ok(livroService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
        return livroService.buscarPorId(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/buscar/titulo")
    public ResponseEntity<?> buscarPorTituloExato(@RequestParam String valor) {
        return livroService.buscarPorTituloExato(valor)
            .map(livro -> ResponseEntity.ok().body((Object) livro))
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/buscar/titulo-contem")
    public ResponseEntity<List<Livro>> buscarPorTrechoDeTitulo(@RequestParam String trecho) {
        return ResponseEntity.ok(livroService.buscarPorTrechoDeTitulo(trecho));
    }

    @GetMapping("/buscar/categoria/{categoriaId}")
    public ResponseEntity<List<Livro>> buscarPorCategoria(@PathVariable Long categoriaId) {
        return ResponseEntity.ok(livroService.buscarPorCategoria(categoriaId));
    }

    record ErrorResponse(String mensagem) {}
}
