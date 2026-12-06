package br.com.controlevalidade.entity;

import static br.com.controlevalidade.entity.Situacao.NO_PRAZO;
import static br.com.controlevalidade.entity.Situacao.PROXIMO;
import static br.com.controlevalidade.entity.Situacao.VENCIDO;
import static br.com.controlevalidade.entity.Situacao.classificar;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

/** Datas controladas: "hoje" é fixo, então o resultado não depende do dia em que o teste roda. */
class SituacaoTest {

    private static final LocalDate HOJE = LocalDate.of(2026, 11, 16);

    @Test
    void produtoDentroDaValidade() {
        assertEquals(NO_PRAZO, classificar(HOJE.plusDays(31), HOJE));
        assertEquals(NO_PRAZO, classificar(HOJE.plusMonths(6), HOJE));
    }

    @Test
    void produtoProximoDoVencimento() {
        assertEquals(PROXIMO, classificar(HOJE, HOJE));
        assertEquals(PROXIMO, classificar(HOJE.plusDays(15), HOJE));
        assertEquals(PROXIMO, classificar(HOJE.plusDays(30), HOJE));
    }

    @Test
    void produtoVencido() {
        assertEquals(VENCIDO, classificar(HOJE.minusDays(1), HOJE));
        assertEquals(VENCIDO, classificar(HOJE.minusMonths(2), HOJE));
    }
}
