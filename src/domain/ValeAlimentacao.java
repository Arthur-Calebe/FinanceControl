package domain;

import domain.enums.CategoriaDespesa;
import exception.CategoriaNaoPermitidaException;
import exception.SaldoInsuficienteException;
import exception.ValorInvalidoException;

import java.time.LocalDate;

public class ValeAlimentacao extends Cartao{
    public ValeAlimentacao(String nome, double saldo) {
        super(nome, saldo);
    }

    @Override
    public void registrarGasto(double valor, String descricao, CategoriaDespesa categoria, LocalDate date) {
        if (valor <= 0) {
            throw new ValorInvalidoException("Valor inválido inserido!");
        } else if (categoria.isAceitoNoVale() == false) {
            throw new CategoriaNaoPermitidaException("Método de pagamento não foi aceito");
        } else if (valor > saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente para a compra!");
        }else {
            saldo -= valor;
        }
    }
}
