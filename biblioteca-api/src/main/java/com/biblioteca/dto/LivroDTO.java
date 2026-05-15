package com.biblioteca.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class LivroDTO {

    @NotBlank(message = "O título do livro é obrigatório")
    private String titulo;

    @NotBlank(message = "O ISBN do livro é obrigatório")
    private String isbn;

    @NotNull(message = "O ID da categoria é obrigatório")
    private Long categoriaId;

    public LivroDTO() {}

    public LivroDTO(String titulo, String isbn, Long categoriaId) {
        this.titulo = titulo;
        this.isbn = isbn;
        this.categoriaId = categoriaId;
    }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public Long getCategoriaId() { return categoriaId; }
    public void setCategoriaId(Long categoriaId) { this.categoriaId = categoriaId; }
}
