
package br.com.controlevalidade.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import br.com.controlevalidade.entity.Produto;
import br.com.controlevalidade.entity.Situacao;
import br.com.controlevalidade.repository.ProdutoRepository;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

@DataJpaTest
@Import(ProdutoService.class)
class ProdutoServiceTest {

    @Autowired
    private ProdutoRepository repository;

    @Autowired
    private ProdutoService service;

    private final LocalDate hoje = LocalDate.now();

    @BeforeEach
    void cadastrarProdutos() {
        repository.deleteAll();

        criarProduto("P001", hoje.minusDays(1));
        criarProduto("P002", hoje);
        criarProduto("P003", hoje.plusDays(30));
        criarProduto("P004", hoje.plusDays(31));
    }

    private void criarProduto(String codigo, LocalDate validade) {
        Produto produto = new Produto();
        produto.setNome("Produto de teste");
        produto.setCodigo(codigo);
        produto.setCategoria("Alimentos");
        produto.setDataValidade(validade);
        produto.setQuantidade(10);

        repository.save(produto);
    }

    @Test
    void deveFiltrarProdutosPorSituacao() {
        assertEquals(1, service.listar(Situacao.VENCIDO).size());
        assertEquals(2, service.listar(Situacao.PROXIMO).size());
        assertEquals(1, service.listar(Situacao.NO_PRAZO).size());
    }

    @Test
    void deveContarProdutosPorSituacao() {
        assertEquals(1, service.contar(Situacao.VENCIDO));
        assertEquals(2, service.contar(Situacao.PROXIMO));
        assertEquals(1, service.contar(Situacao.NO_PRAZO));
    }

    @Test
    void deveListarTodosQuandoNaoExisteFiltro() {
        assertEquals(4, service.listar(null).size());
    }
}
