package com.biblioteca;

import com.biblioteca.repository.CategoriaRepository;
import com.biblioteca.repository.LivroRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Teste de integração que verifica:
 *  1. O contexto Spring inicializa sem erros.
 *  2. As tabelas tb_categoria e tb_livro são criadas no H2.
 *  3. O DataLoader popula o banco corretamente.
 */
@SpringBootTest
class BibliotecaApiApplicationTests {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private LivroRepository livroRepository;

    @Test
    void contextLoads() {
        // Verifica que o contexto Spring foi inicializado com sucesso
    }

    @Test
    void tabelasDevemSerCriadasEPopuladas() {
        // Verifica que as tabelas existem e têm dados
        long totalCategorias = categoriaRepository.count();
        long totalLivros = livroRepository.count();

        assertThat(totalCategorias).isGreaterThan(0);
        assertThat(totalLivros).isGreaterThan(0);

        System.out.println("✅ tb_categoria: " + totalCategorias + " registros");
        System.out.println("✅ tb_livro:     " + totalLivros + " registros");
    }

    @Test
    void buscaPorTituloExatoDeveRetornarLivro() {
        var resultado = livroRepository.findByTitulo("Dom Casmurro");
        assertThat(resultado).isPresent();
        assertThat(resultado.get().getIsbn()).isEqualTo("978-85-00-00001-1");
    }

    @Test
    void buscaPorTituloContendoDeveRetornarMultiplos() {
        var resultado = livroRepository.findByTituloContainingIgnoreCase("dom");
        // "Dom Casmurro" deve aparecer
        assertThat(resultado).isNotEmpty();
        assertThat(resultado.stream().anyMatch(l -> l.getTitulo().equals("Dom Casmurro"))).isTrue();
    }

    @Test
    void buscaPorCategoriaDeveRetornarLivrosDaCategoria() {
        var categoria = categoriaRepository.findByNome("Romance");
        assertThat(categoria).isPresent();

        var livrosDaCategoria = livroRepository.findByCategoria(categoria.get());
        assertThat(livrosDaCategoria).isNotEmpty();
        assertThat(livrosDaCategoria).allMatch(l -> l.getCategoria().getNome().equals("Romance"));
    }
}
