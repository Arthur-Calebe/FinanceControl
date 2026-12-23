package domain;

import domain.enums.CategoriaDespesa;
import exception.SaldoInsuficienteException;
import exception.ValorInvalidoException;

import java.time.LocalDate;

public class CartaoDebito extends Cartao{
    public CartaoDebito(String nome, double saldo) {
        super(nome, saldo);
    }

    @Override
    public void registrarGasto(double valor, String descricao, CategoriaDespesa categoria, LocalDate date) {
        if (valor <= 0){
            throw new ValorInvalidoException("Valor inválido inserido!");
        } else if (valor > saldo) {
            throw new SaldoInsuficienteException("Seu saldo é insuficiente para essa compra!");
        }else {
            saldo -= valor;
        }
    }


}
