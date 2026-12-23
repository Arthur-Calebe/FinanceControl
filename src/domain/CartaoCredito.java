package domain;

import domain.enums.CategoriaDespesa;
import exception.LimiteExcedidoException;
import exception.ValorInvalidoException;

import java.time.LocalDate;

public class CartaoCredito extends Cartao{
    private double limiteTotal;
    private double faturaAtual;
    private int diaFechamento;

    public CartaoCredito(String nome, double limiteTotal, int diaFechamento) {
        super(nome, 0);
        this.saldo = limiteTotal;
        this.limiteTotal = limiteTotal;
        this.diaFechamento = diaFechamento;
    }

    @Override
    public void registrarGasto(double valor, String descricao, CategoriaDespesa categoria, LocalDate date) {
        if (valor <= 0){
            throw new ValorInvalidoException("Valor inválido inserido!");
        } else if (faturaAtual + valor > limiteTotal) {
            throw new LimiteExcedidoException("Limíte da conta foi excedido!");
        }else {
            faturaAtual += valor;
        }
    }

    public void pagarFatura(double valor){
        if (valor <= 0 && valor > faturaAtual){
            throw new ValorInvalidoException("Valor inválido inserido!");
        }else {
            faturaAtual -= valor;
        }
    }
}
