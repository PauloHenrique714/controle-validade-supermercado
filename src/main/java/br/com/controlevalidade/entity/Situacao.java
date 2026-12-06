package br.com.controlevalidade.entity;

import java.time.LocalDate;

/** Situação de validade de um produto, calculada a partir da data de validade. */
public enum Situacao {

    VENCIDO("Vencido", "✕", "situacao-vencido"),
    PROXIMO("Próximo do vencimento", "!", "situacao-proximo"),
    NO_PRAZO("Dentro da validade", "✓", "situacao-prazo");

    /** Dias, a partir de hoje (inclusive), em que o produto é considerado próximo do vencimento. */
    public static final int DIAS_ALERTA = 30;

    private final String rotulo;
    private final String simbolo;
    private final String classeCss;

    Situacao(String rotulo, String simbolo, String classeCss) {
        this.rotulo = rotulo;
        this.simbolo = simbolo;
        this.classeCss = classeCss;
    }

    public String getRotulo() {
        return rotulo;
    }

    public String getSimbolo() {
        return simbolo;
    }

    public String getClasseCss() {
        return classeCss;
    }

    /**
     * Vencido: validade anterior a hoje.
     * Próximo do vencimento: de hoje até hoje + 30 dias, inclusive.
     * Dentro da validade: mais de 30 dias.
     */
    public static Situacao classificar(LocalDate dataValidade, LocalDate hoje) {
        if (dataValidade.isBefore(hoje)) {
            return VENCIDO;
        }
        if (dataValidade.isAfter(hoje.plusDays(DIAS_ALERTA))) {
            return NO_PRAZO;
        }
        return PROXIMO;
    }
}
