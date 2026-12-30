package domain;

import domain.enums.CategoriaDespesa;
import domain.enums.TipoTransacao;
import exception.ValorInvalidoException;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Transacao {
    private final String descricao;
    private final double valor;
    private final LocalDate date;
    private final TipoTransacao tipo;
    private final CategoriaDespesa categoria;
    private final String nomeCartao;


    public Transacao(String descricao, double valor, LocalDate date, TipoTransacao tipo, CategoriaDespesa categoria, String nomeCartao) {
        this.descricao = descricao;
        if (valor <= 0){
            throw new ValorInvalidoException("Valor inválido inserido!");
        }
        this.valor = valor;
        this.date = date;
        this.tipo = tipo;
        this.categoria = categoria;
        this.nomeCartao = nomeCartao;
    }

    @Override
    public String toString() {
        String dataFormatada = date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        String categoriaTexto = (categoria != null) ? categoria.getDescricao() : "N/A";
        String valorFormatado = String.format("%.2f", valor);

        return "[" + dataFormatada + "] " +
                tipo.getDescricao() +
                " | " + categoriaTexto +
                " | " + descricao +
                " | R$ " + valorFormatado +
                " | Cartão: " + nomeCartao;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getValor() {
        return valor;
    }

    public LocalDate getDate() {
        return date;
    }

    public TipoTransacao getTipo() {
        return tipo;
    }

    public CategoriaDespesa getCategoria() {
        return categoria;
    }

    public String getNomeCartao() {
        return nomeCartao;
    }

    public String getData() {
        return String.valueOf(date);
    }
}
