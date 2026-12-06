package br.com.controlevalidade.entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import java.time.LocalDate;
import java.util.Set;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class ProdutoValidacaoTest {

    private static ValidatorFactory fabrica;
    private static Validator validator;

    @BeforeAll
    static void iniciar() {
        fabrica = Validation.buildDefaultValidatorFactory();
        validator = fabrica.getValidator();
    }

    @AfterAll
    static void encerrar() {
        fabrica.close();
    }

    private Produto produtoValido() {
        Produto p = new Produto();
        p.setNome("Leite integral 1 L");
        p.setCodigo("P0003");
        p.setCategoria("Laticínios");
        p.setDataValidade(LocalDate.of(2026, 11, 20));
        p.setQuantidade(10);
        return p;
    }

    @Test
    void aceitaProdutoValidoComQuantidadeZero() {
        Produto p = produtoValido();
        p.setQuantidade(0);
        assertTrue(validator.validate(p).isEmpty());
    }

    @Test
    void rejeitaQuantidadeNegativa() {
        Produto p = produtoValido();
        p.setQuantidade(-1);

        Set<ConstraintViolation<Produto>> violacoes = validator.validate(p);

        assertEquals(1, violacoes.size());
        assertEquals("quantidade", violacoes.iterator().next().getPropertyPath().toString());
    }
}
