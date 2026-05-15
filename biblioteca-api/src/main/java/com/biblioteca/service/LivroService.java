package com.biblioteca.service;

import com.biblioteca.dto.LivroDTO;
import com.biblioteca.model.Categoria;
import com.biblioteca.model.Livro;
import com.biblioteca.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class LivroService {

    private final LivroRepository livroRepository;
    private final CategoriaService categoriaService;

    @Autowired
    public LivroService(LivroRepository livroRepository, CategoriaService categoriaService) {
        this.livroRepository = livroRepository;
        this.categoriaService = categoriaService;
    }

    @Transactional
    public Livro salvar(LivroDTO dto) {
        Categoria categoria = categoriaService.buscarPorId(dto.getCategoriaId())
            .orElseThrow(() -> new IllegalArgumentException(
                "Categoria não encontrada com ID: " + dto.getCategoriaId()
            ));
        if (livroRepository.existsByIsbn(dto.getIsbn())) {
            throw new IllegalArgumentException("Já existe um livro com o ISBN: " + dto.getIsbn());
        }
        Livro livro = new Livro(dto.getTitulo(), dto.getIsbn(), categoria);
        return livroRepository.save(livro);
    }

    @Transactional(readOnly = true)
    public List<Livro> listarTodos() {
        return livroRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Livro> buscarPorTituloExato(String titulo) {
        return livroRepository.findByTitulo(titulo);
    }

    @Transactional(readOnly = true)
    public List<Livro> buscarPorTrechoDeTitulo(String trecho) {
        return livroRepository.findByTituloContainingIgnoreCase(trecho);
    }

    @Transactional(readOnly = true)
    public List<Livro> buscarPorCategoria(Long categoriaId) {
        return livroRepository.findByCategoriaId(categoriaId);
    }

    @Transactional(readOnly = true)
    public Optional<Livro> buscarPorId(Long id) {
        return livroRepository.findById(id);
    }
}
